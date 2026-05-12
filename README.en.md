# TMS Service System

The TMS (Transportation Management System) Service System is a microservice architecture for logistics order and user management, built on Spring Boot. The system adopts a frontend-backend separation design, providing comprehensive functionalities for order management, file storage, user and driver management.

## Project Architecture

```
tms-service/
├── common/          # Common module (generic responses, pagination configuration, Minio auto-configuration)
├── database/        # Database foundation layer (entity base classes, generic field auto-filling)
├── file-svc/        # File service (MinIO object storage integration)
├── order-svc/       # Order service (order synchronization, querying, status management)
└── user-svc/        # User service (user, driver, and role management)
```

## Technology Stack

- **Framework**: Spring Boot 3.x
- **Persistence Layer**: MyBatis-Flex
- **File Storage**: MinIO
- **Security Authentication**: JWT (RSA asymmetric encryption)
- **API Documentation**: SpringDoc OpenAPI

## Core Features

### 1. Common Module (common)

-