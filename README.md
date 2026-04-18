# orders-api-gitops-showcase

Projet de démonstration **GitHub-ready** pour présenter une chaîne **CI/CD + GitOps** moderne autour de :

- **Spring Boot 3 / Java 17**
- **Jenkins** pour le build, les tests, l'analyse qualité, la construction et la publication de l'image Docker
- **Kubernetes** pour l'exécution de l'application
- **ArgoCD** pour le déploiement GitOps
- **JUnit / Mockito / MockMvc** pour les tests

## Objectif

Ce dépôt montre comment industrialiser une API Java orientée production avec :

1. pipeline CI dans Jenkins
2. image Docker versionnée
3. manifests Kubernetes versionnés dans Git
4. déploiement automatique via ArgoCD
5. rollback et traçabilité par commit Git

## Architecture

```mermaid
flowchart LR
    Dev[Developer push on GitHub] --> Jenkins[Jenkins Pipeline]
    Jenkins --> Test[Unit + Integration Tests]
    Jenkins --> Build[Build JAR]
    Build --> Docker[Docker Build & Push]
    Docker --> GitOps[Update Kubernetes image tag in Git]
    GitOps --> ArgoCD[ArgoCD Sync]
    ArgoCD --> K8s[Kubernetes Cluster]
    K8s --> App[Orders API]
```

## Structure du dépôt

```text
.
├── .github/workflows/ci.yml
├── argocd/application.yaml
├── k8s/base/
│   ├── configmap.yaml
│   ├── deployment.yaml
│   ├── ingress.yaml
│   ├── kustomization.yaml
│   └── service.yaml
├── src/
│   ├── main/java/com/example/ordersapi/
│   │   ├── OrdersApiApplication.java
│   │   ├── controller/OrderController.java
│   │   ├── model/Order.java
│   │   └── service/OrderService.java
│   └── test/java/com/example/ordersapi/
│       ├── controller/OrderControllerTest.java
│       └── service/OrderServiceTest.java
├── Dockerfile
├── Jenkinsfile
├── pom.xml
└── README.md
```

## Lancer localement

### Prérequis

- Java 17
- Maven 3.9+
- Docker
- kubectl
- cluster Kubernetes local (minikube, kind, k3d...)

### Exécution locale

```bash
mvn clean test spring-boot:run
```

API disponible sur `http://localhost:8080/api/orders`

### Build

```bash
mvn clean package
```

### Docker

```bash
docker build -t your-dockerhub-user/orders-api:local .
docker run -p 8080:8080 your-dockerhub-user/orders-api:local
```

## Endpoints exposés

### Health

```http
GET /actuator/health
```

### Liste des commandes

```http
GET /api/orders
```

### Création d'une commande

```http
POST /api/orders
Content-Type: application/json

{
  "customerName": "Alice Martin",
  "amount": 149.90,
  "status": "CREATED"
}
```

## Jenkins

Le pipeline Jenkins exécute :

- checkout du code
- tests Maven
- packaging
- build de l'image Docker
- push de l'image dans un registry
- mise à jour du tag d'image dans le manifeste Kubernetes

Variables recommandées :

- `DOCKERHUB_CREDENTIALS_ID`
- `GITOPS_REPO_URL`
- `GITOPS_REPO_CREDENTIALS_ID`
- `DOCKER_IMAGE_REPO`

## ArgoCD

Le fichier `argocd/application.yaml` déclare une `Application` pointant vers `k8s/base`.

### Déploiement ArgoCD

```bash
kubectl apply -n argocd -f argocd/application.yaml
```

## Déploiement Kubernetes

### Appliquer les manifests

```bash
kubectl apply -k k8s/base
```

### Vérifier

```bash
kubectl get pods
kubectl get svc
kubectl get ingress
```

## Ce que ce dépôt démontre sur un CV

- industrialisation d'une API Spring Boot
- maîtrise de Jenkinsfile déclaratif
- compréhension GitOps avec ArgoCD
- packaging Docker et déploiement Kubernetes
- rigueur qualité avec tests automatisés
- documentation exploitable par une équipe produit / DevOps / architecture

## Améliorations possibles

- ajout de Redis
- ajout de Postgres ou MongoDB
- Helm chart
- observabilité Prometheus/Grafana/Datadog
- scans sécurité SAST / Dependency Check / Trivy
- blue/green ou canary deployment

