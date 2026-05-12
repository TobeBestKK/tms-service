

# TMS 服务系统

TMS（Transportation Management System）服务系统是一个基于 Spring Boot 构建的物流订单与用户管理微服务架构。系统采用前后端分离设计，提供完整的订单管理、文件存储、用户及司机管理功能。

## 项目架构

```
tms-service/
├── common/          # 公共模块（通用响应、分页配置、Minio自动配置）
├── database/        # 数据库基础层（实体基类、通用字段填充）
├── file-svc/        # 文件服务（Minio对象存储集成）
├── order-svc/       # 订单服务（订单同步、查询、状态管理）
└── user-svc/        # 用户服务（用户、司机、角色管理）
```

## 技术栈

- **框架**：Spring Boot 3.x
- **持久层**：MyBatis-Flex
- **文件存储**：MinIO
- **安全认证**：JWT (RSA 非对称加密)
- **API文档**：SpringDoc OpenAPI

## 核心功能

### 1. 公共模块 (common)

- `