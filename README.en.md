# TMS Logistics Management System

<p align="center">
  <a href="https://gitee.com/tobebestkk/tms-service">
    <img src="https://gitee.com/tobebestkk/tms-service/badge/star.svg?theme=dark" alt="Gitee stars">
  </a>
  <a href="https://gitee.com/tobebestkk/tms-service">
    <img src="https://gitee.com/tobebestkk/tms-service/badge/fork.svg?theme=dark" alt="Gitee forks">
  </a>
</p>

## Project Introduction

TMS (Transportation Management System) is a logistics transportation management platform built on a microservices architecture, utilizing technology stacks such as Spring Cloud, Dubbo, and MyBatis-Plus. The system provides core functionalities including order management, warehouse management, logistics tracking, file management, user management, and an AI-powered intelligent customer service.

## System Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                         Microservices Architecture              │
├─────────────┬─────────────┬─────────────┬─────────────┬─────────┤
│  order-svc  │  user-svc   │  logistics  │  file-svc   │ site-   │
│  (Order)    │  (User)     │   -svc      │  (File)     │  svc    │
│   :8081     │   :8082     │   :8083     │   :8085     │ :8084   │
├─────────────┴─────────────┴─────────────┴─────────────┴─────────┤
│                         AI Service (ai-svc)                     │
├─────────────────────────────────────────────────────────────────┤
│                      Nacos / MySQL / RabbitMQ                   │
└─────────────────────────────────────────────────────────────────┘
```

## Technology Stack

- **Backend Framework**: Spring Boot 3.x
- **Microservices**: Dubbo 3.x (RPC), Spring Cloud Gateway
- **Database**: MySQL 8.0 + MyBatis-Flex
- **Cache**: Redis
- **Message Queue**: RabbitMQ
- **Registry & Configuration Center**: Nacos
- **Object Storage**: MinIO
- **Scheduled Tasks**: XXL-JOB
- **AI Capabilities**: Spring AI (OpenAI)

## Core Modules

### 1. Order Service (order-svc)
- Order Management: Create, read, update, delete, and status updates
- Material Management: Maintenance of material basic information
- Warehouse Management: Maintenance of warehouse information
- Return Order Management: Handling return processes
- Order Synchronization: Sync order data with external ERP systems

### 2. User Service (user-svc)
- User registration, login, and role binding
- Driver Management: Maintenance of driver information
- Scheduled Tasks: Synchronize user roles

### 3. Logistics Service (logistics-svc)
- Logistics Tracking: Record logistics operation details
- Track Query: Query logistics trajectory by order ID
- Order Sync Consumer: Receive RabbitMQ order synchronization messages

### 4. File Service (file-svc)
- File upload, download, and deletion
- Integration with MinIO object storage
- Module Association: Support storage association with business modules

### 5. Site Service (site-svc)
- Site Management: Maintain logistics site information

### 6. AI Service (ai-svc)
- AI Intelligent Customer Service: Dialogue service based on large language models
- Knowledge Base Management: Support uploading knowledge base content
- Tool Integration: Date/time queries, data queries, etc.

## Quick Start

### Environment Requirements
- JDK 21+
- Maven 3.8+
- MySQL 8.0+
- Redis
- RabbitMQ
- Nacos
- MinIO

### Configuration Guide

Project configurations are centrally managed via Nacos. Configuration files are located in the `nacos-config` directory:

- `jdbc.yml` - Database configuration
- `order.yml` - Order service configuration
- `role.yml` - Role configuration
- `jwt.yml` - JWT configuration

### Import Nacos Configurations

**Method 1: Manual Import via Nacos Console**  
Log in to the Nacos console, navigate to "Configuration Management" → "Configuration List", click "Import Configuration", and import each file from the `nacos-config` directory.

**Method 2: Automated Import via Nacos Open API**
```bash
# Import jdbc.yml
curl -X POST "http://localhost:8848/nacos/v1/cs/configs?dataId=jdbc.yml&group=DEFAULT_GROUP&content=$(cat nacos-config/jdbc.yml)"

# Import order.yml
curl -X POST "http://localhost:8848/nacos/v1/cs/configs?dataId=order.yml&group=DEFAULT_GROUP&content=$(cat nacos-config/order.yml)"

# Import role.yml
curl -X POST "http://localhost:8848/nacos/v1/cs/configs?dataId=role.yml&group=DEFAULT_GROUP&content=$(cat nacos-config/role.yml)"

# Import jwt.yml
curl -X POST "http://localhost:8848/nacos/v1/cs/configs?dataId=jwt.yml&group=DEFAULT_GROUP&content=$(cat nacos-config/jwt.yml)"
```

### Database Initialization

Execute SQL scripts in the `sql` directory:
1. `init.sql` - Initialize database schema
2. `init-data.sql` - Initialize base data
3. `tms_logistics_record.sql` - Logistics record table (create separately if needed)

### Build the Project

```bash
mvn clean package -DskipTests
```

### Docker Deployment

The project provides a one-click Docker Compose deployment:

```bash
docker-compose up -d
```

Dockerfiles for each service are located in their respective module directories:
- `order-svc/Dockerfile`
- `user-svc/Dockerfile`
- `logistics-svc/Dockerfile`
- `file-svc/Dockerfile`
- `site-svc/Dockerfile`

### Service Ports

| Service | HTTP Port | RPC Port |
|---------|-----------|----------|
| order-svc | 8081 | 50051 |
| user-svc | 8082 | - |
| logistics-svc | 8083 | 50053 |
| file-svc | 8085 | 50052 |
| site-svc | 8084 | 50054 |

## API Documentation

Each service integrates Swagger/OpenAPI. After starting services, access:

- order-svc: http://localhost:8081/swagger-ui.html
- user-svc: http://localhost:8082/swagger-ui.html
- logistics-svc: http://localhost:8083/swagger-ui.html
- file-svc: http://localhost:8085/swagger-ui.html
- site-svc: http://localhost:8084/swagger-ui.html
- ai-svc: http://localhost:8086/swagger-ui.html

## Project Structure

```
tms-service/
├── ai-svc/                 # AI Intelligent Service
├── common/                 # Common Module
│   └── src/main/java/com/lk/tms/common/
│       ├── ApiResponse.java        # Unified Response
│       ├── PageQuery.java          # Pagination Query
│       ├── UserContext.java        # User Context
│       └── autoconfig/             # Auto-configuration
├── database/               # Database Common Module
│   └── src/main/java/com/lk/tms/database/
│       ├── BaseModel.java          # Base Model
│       └── CommonFieldSetter.java  # Common Field Setter
├── file-api/               # File Service API
├── file-svc/               # File Service Implementation
├── logistics-svc/          # Logistics Service
├── nacos-config/           # Nacos Configuration Files
├── order-api/              # Order Service API
├── order-svc/              # Order Service Implementation
├── site-svc/               # Site Service
├── sql/                    # Database Scripts
├── user-api/               # User Service API
└── user-svc/               # User Service Implementation
```

## Core Feature Examples

### Order Synchronization API
```http
POST /v1/order/sync?appKey=xxx&signature=xxx
Content-Type: application/json

{
  "erpId": "ERP20240101",
  "orderCode": "TMS001",
  "customer": "Customer Name",
  "items": [...]
}
```

### Logistics Tracking Query
```http
GET /v1/logistics/track/{orderId}
```

### File Upload
```http
POST /v1/file/uploading
Content-Type: multipart/form-data

file: [File]
```

## License

This project is intended solely for learning and communication purposes.

## Notes

1. On first startup, ensure middleware such as Nacos, MySQL, Redis, and RabbitMQ are running properly.
2. Modify sensitive information in configuration files according to your environment.
3. In production environments, securely manage keys in `application.yml`.