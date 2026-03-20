# 🏗️ E-Commerce Microservices Platform

A production-ready microservices architecture implementing domain-driven design with Spring Boot, service discovery, and containerized deployment.

## 🎯 Microservices Architecture

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Order UI      │    │  Mobile App     │    │  External APIs  │
│   (React SPA)   │    │  (Future)       │    │                 │
└─────────┬───────┘    └─────────┬───────┘    └─────────┬───────┘
          │                      │                      │
          └──────────────────────┼──────────────────────┘
                                 │
                    ┌─────────────▼─────────────┐
                    │      API Gateway         │
                    │   - Authentication       │
                    │   - Rate Limiting        │
                    │   - Request Routing      │
                    └─────────────┬─────────────┘
                                 │
          ┌──────────────────────┼──────────────────────┐
          │                      │                      │
┌─────────▼─────────┐  ┌─────────▼─────────┐  ┌─────────▼─────────┐
│   User Service    │  │  Product Service │  │  Order Service   │
│   - Auth          │  │  - Catalog       │  │  - Order Mgmt    │
│   - User Profile  │  │  - Inventory     │  │  - Processing    │
│   - JWT Tokens    │  │  - Pricing       │  │  - History       │
└───────────────────┘  └───────────────────┘  └───────────────────┘
          │                      │                      │
          └──────────────────────┼──────────────────────┘
                                 │
                    ┌─────────────▼─────────────┐
                    │     Eureka Server         │
                    │   (Service Discovery)     │
                    │   - Health Checks         │
                    │   - Load Balancing        │
                    └─────────────┬─────────────┘
                                 │
          ┌──────────────────────┼──────────────────────┐
          │                      │                      │
┌─────────▼─────────┐  ┌─────────▼─────────┐  ┌─────────▼─────────┐
│ Notification Svc  │  │ Integration Svc   │  │  Analytics Svc   │
│ - Email/SMS       │  │ - Event Bus       │  │  - Metrics       │
│ - Push Notifs     │  │ - Message Queue   │  │  - Reports       │
│ - Templates       │  │ - Data Sync       │  │  - Dashboards    │
└───────────────────┘  └───────────────────┘  └───────────────────┘
```

## 📋 Service Catalog

| Service | Port | Technology | Database | Primary Responsibility |
|---------|------|------------|----------|----------------------|
| **eureka-server** | 8761 | Spring Boot | - | Service Discovery & Registry |
| **api-gateway** | 8080 | Spring Cloud Gateway | - | API Routing, Security, Rate Limiting |
| **user-service** | 8084 | Spring Boot | MySQL | User Management, Authentication |
| **product-service** | 8082 | Spring Boot | PostgreSQL | Product Catalog, Inventory |
| **notification-service** | 8085 | Spring Boot | - | Email, SMS, Push Notifications |
| **integration-service** | 8086 | Spring Boot | - | Event Processing, Message Queue |
| **order-ui** | 3000 | React | - | Frontend Application |

## 🚀 Quick Start

### **Prerequisites**
- Java 17+
- Maven 3.6+
- Node.js 16+
- Docker & Docker Compose
- MySQL 8.0+
- PostgreSQL 15+
- RabbitMQ 3.9+

### **Option 1: Docker Compose (Recommended)**
```bash
# Start all services
docker-compose up -d

# View logs
docker-compose logs -f

# Stop services
docker-compose down
```

### **Option 2: Manual Start**
```bash
# 1. Start Infrastructure
docker run -d --name mysql -p 3306:3306 -e MYSQL_ROOT_PASSWORD=root mysql:8.0
docker run -d --name postgres -p 5432:5432 -e POSTGRES_DB=orderdb postgres:15
docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:3-management

# 2. Start Services (in separate terminals)
cd eureka-server && mvn spring-boot:run
cd api-gateway && mvn spring-boot:run
cd user && mvn spring-boot:run
cd product-service && mvn spring-boot:run
cd notification-service && mvn spring-boot:run
cd integration-service && mvn spring-boot:run

# 3. Start Frontend
cd order-ui && npm install && npm start
```

## 🔗 Access Points

| Application | URL | Description |
|-------------|-----|-------------|
| **Eureka Dashboard** | http://localhost:8761 | Service Registry UI |
| **API Gateway** | http://localhost:8080 | Main API Entry Point |
| **Order UI** | http://localhost:3000 | Frontend Application |
| **RabbitMQ Management** | http://localhost:15672 | Message Queue UI |

## 🏛️ Microservices Patterns

### **Service Discovery**
- **Eureka Server**: Central service registry
- **Health Checks**: Automatic service health monitoring
- **Load Balancing**: Client-side load balancing

### **API Gateway**
- **Single Entry Point**: Unified API access
- **Authentication**: JWT token validation
- **Rate Limiting**: Request throttling
- **Routing**: Dynamic service routing

### **Communication Patterns**
- **Synchronous**: REST APIs via HTTP
- **Asynchronous**: RabbitMQ message queues
- **Event-Driven**: Domain events propagation

### **Data Management**
- **Database per Service**: Isolated data ownership
- **Eventual Consistency**: Data synchronization
- **CQRS**: Command Query Responsibility Segregation

## 🔐 Security Architecture

### **Authentication Flow**
```
1. User → /users/login (Gateway)
2. Gateway → User Service
3. User Service → JWT Token
4. Token stored in client
5. Subsequent requests include JWT
6. Gateway validates token
7. Forward to target service
```

### **Authorization**
- **Role-Based Access Control (RBAC)**
- **Service-level security**
- **Gateway-level policies**
- **OAuth2/JWT standards**

## 📊 Monitoring & Observability

### **Health Checks**
```bash
# Service health endpoints
GET /actuator/health
GET /actuator/info
GET /actuator/metrics
```

### **Endpoints**
- **Eureka**: http://localhost:8761/actuator/health
- **Gateway**: http://localhost:8080/actuator/health
- **User Service**: http://localhost:8084/actuator/health
- **Product Service**: http://localhost:8082/actuator/health

## 🔧 Configuration

### **Environment Variables**
```bash
# Database Configuration
MYSQL_HOST=localhost
MYSQL_PORT=3306
MYSQL_DATABASE=cbi
MYSQL_USERNAME=root
MYSQL_PASSWORD=root

POSTGRES_HOST=localhost
POSTGRES_PORT=5432
POSTGRES_DATABASE=orderdb
POSTGRES_USERNAME=postgres
POSTGRES_PASSWORD=password

# Service Discovery
EUREKA_HOST=localhost
EUREKA_PORT=8761

# Message Queue
RABBITMQ_HOST=localhost
RABBITMQ_PORT=5672
RABBITMQ_USERNAME=guest
RABBITMQ_PASSWORD=guest
```

### **Service Configuration**
```yaml
# application.yml example
server:
  port: 8084

spring:
  application:
    name: USER-SERVICE
  datasource:
    url: jdbc:mysql://${MYSQL_HOST:localhost}:${MYSQL_PORT:3306}/${MYSQL_DATABASE:cbi}
    username: ${MYSQL_USERNAME:root}
    password: ${MYSQL_PASSWORD:root}

eureka:
  client:
    service-url:
      defaultZone: http://${EUREKA_HOST:localhost}:${EUREKA_PORT:8761}/eureka
```

## 🐳 Containerization

### **Docker Images**
```bash
# Build images
docker build -t ecommerce/eureka-server:latest ./eureka-server
docker build -t ecommerce/api-gateway:latest ./api-gateway
docker build -t ecommerce/user-service:latest ./user
docker build -t ecommerce/product-service:latest ./product-service
docker build -t ecommerce/notification-service:latest ./notification-service
docker build -t ecommerce/integration-service:latest ./integration-service
docker build -t ecommerce/order-ui:latest ./order-ui
```

### **Kubernetes Deployment**
```yaml
# Example Kubernetes deployment
apiVersion: apps/v1
kind: Deployment
metadata:
  name: user-service
spec:
  replicas: 3
  selector:
    matchLabels:
      app: user-service
  template:
    metadata:
      labels:
        app: user-service
    spec:
      containers:
      - name: user-service
        image: ecommerce/user-service:latest
        ports:
        - containerPort: 8084
```

## 🔄 CI/CD Pipeline

### **GitHub Actions Workflow**
```yaml
name: Microservices CI/CD

on:
  push:
    branches: [ main, develop ]
  pull_request:
    branches: [ main ]

jobs:
  test:
    runs-on: ubuntu-latest
    strategy:
      matrix:
        service: [eureka-server, api-gateway, user, product-service, notification-service, integration-service]
    
    steps:
    - uses: actions/checkout@v3
    - name: Set up JDK 17
      uses: actions/setup-java@v3
      with:
        java-version: '17'
    - name: Run tests
      working-directory: ${{ matrix.service }}
      run: mvn clean test

  build:
    needs: test
    runs-on: ubuntu-latest
    steps:
    - uses: actions/checkout@v3
    - name: Build Docker images
      run: |
        docker build -t ecommerce/${{ matrix.service }}:latest ./${{ matrix.service }}
```

## 📈 Scalability Patterns

### **Horizontal Scaling**
- **Stateless Services**: Easy horizontal scaling
- **Load Balancing**: Multiple instances per service
- **Auto-scaling**: Based on CPU/memory metrics

### **Resilience Patterns**
- **Circuit Breaker**: Hystrix/Spring Circuit Breaker
- **Retry Mechanisms**: Configurable retry policies
- **Fallback Methods**: Graceful degradation
- **Bulkhead Pattern**: Service isolation

## 🎯 Development Guidelines

### **Service Design Principles**
1. **Single Responsibility**: One business capability per service
2. **Loose Coupling**: Minimal dependencies between services
3. **High Cohesion**: Related functionality grouped together
4. **Database per Service**: Independent data ownership
5. **API-first Design**: Contract-driven development

### **Code Structure**
```
service-name/
├── src/main/java/com/ecommerce/service/
│   ├── controller/     # REST endpoints
│   ├── service/        # Business logic
│   ├── repository/     # Data access
│   ├── dto/           # Data transfer objects
│   ├── config/        # Configuration classes
│   ├── exception/     # Custom exceptions
│   └── domain/        # Domain models
├── src/main/resources/
│   ├── application.yml
│   └── application-prod.yml
├── src/test/java/     # Unit tests
├── Dockerfile
└── pom.xml
```

## 🧪 Testing Strategy

### **Unit Tests**
```bash
# Run all tests
mvn test

# Run tests with coverage
mvn clean test jacoco:report
```

### **Integration Tests**
```bash
# Run integration tests
mvn verify -P integration-test
```

### **Contract Testing**
```bash
# Pact contract tests
mvn pact:verify
```

## 📚 API Documentation

### **OpenAPI/Swagger**
- **Gateway API**: http://localhost:8080/swagger-ui.html
- **User Service**: http://localhost:8084/swagger-ui.html
- **Product Service**: http://localhost:8082/swagger-ui.html

### **Key Endpoints**
```bash
# Authentication
POST /users/register    # User registration
POST /users/login       # User login
POST /users/refresh     # Token refresh

# Products
GET /products           # Get all products
POST /products          # Create product (admin)
PUT /products/{id}      # Update product (admin)
DELETE /products/{id}    # Delete product (admin)

# Users
GET /users/{id}         # Get user by ID
GET /users/username/{username}  # Get user by username
```

---

This microservices architecture ensures scalability, maintainability, and resilience for enterprise-grade e-commerce applications.
#   e n t e r p r i s e - i n t e g r a t i o n - s y s t e m  
 