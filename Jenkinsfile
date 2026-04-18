pipeline {
    agent any

    environment {
        APP_NAME = 'orders-api'
        IMAGE_REPO = 'your-dockerhub-user/orders-api'
        IMAGE_TAG = "${env.BUILD_NUMBER}"
    }

    options {
        timestamps()
        disableConcurrentBuilds()
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build & Test') {
            steps {
                sh 'mvn clean test package'
            }
        }

        stage('Build Docker Image') {
            steps {
                sh 'docker build -t ${IMAGE_REPO}:${IMAGE_TAG} .'
            }
        }

        stage('Push Docker Image') {
            steps {
                script {
                    withCredentials([usernamePassword(credentialsId: 'DOCKERHUB_CREDENTIALS_ID', usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
                        sh 'echo $DOCKER_PASS | docker login -u $DOCKER_USER --password-stdin'
                        sh 'docker push ${IMAGE_REPO}:${IMAGE_TAG}'
                    }
                }
            }
        }

        stage('Update GitOps Manifests') {
            steps {
                sh '''
                  sed -i "s|image: .*|image: ${IMAGE_REPO}:${IMAGE_TAG}|" k8s/base/deployment.yaml
                  git config user.email "jenkins@local"
                  git config user.name "jenkins"
                  git add k8s/base/deployment.yaml
                  git diff --cached --quiet || git commit -m "chore: deploy image ${IMAGE_TAG}"
                  # git push origin main
                '''
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
        }
        success {
            echo 'Pipeline completed successfully.'
        }
        failure {
            echo 'Pipeline failed.'
        }
    }
}
