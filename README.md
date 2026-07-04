
# TMS 物流管理系统

<p align="center">
  <a href="https://gitee.com/tobebestkk/tms-service">
    <img src="https://gitee.com/tobebestkk/tms-service/badge/star.svg?theme=dark" alt="Gitee stars">
  </a>
  <a href="https://gitee.com/tobebestkk/tms-service">
    <img src="https://gitee.com/tobebestkk/tms-service/badge/fork.svg?theme=dark" alt="Gitee forks">
  </a>
</p>

## 项目介绍

TMS（Transportation Management System）物流管理系统是一个基于微服务架构的物流运输管理平台，采用 Spring Cloud、Dubbo、MyBatis-Plus 等技术栈构建。系统提供订单管理、仓储管理、物流轨迹追踪、文件管理、用户管理以及 AI 智能客服等核心功能。

## 系统架构

```
┌─────────────────────────────────────────────────────────────────┐
│                         微服务架构                               │
├─────────────┬─────────────┬─────────────┬─────────────┬─────────┤
│  order-svc  │  user-svc   │  logistics  │  file-svc   │ site-   │
│  (订单服务) │  (用户服务) │   -svc      │  (文件服务) │  svc    │
│   :8081     │   :8082     │   :8083     │   :8085     │ :8084   │
├─────────────┴─────────────┴─────────────┴─────────────┴─────────┤
│                         AI 服务 (ai-svc)                         │
├─────────────────────────────────────────────────────────────────┤
│                      Nacos / MySQL / RabbitMQ                   │
└─────────────────────────────────────────────────────────────────┘
```

## 技术栈

- **后端框架**: Spring Boot 3.x
- **微服务**: Dubbo 3.x (RPC), Spring Cloud Gateway
- **数据库**: MySQL 8.0 + MyBatis-Flex
- **缓存**: Redis
- **消息队列**: RabbitMQ
- **注册/配置中心**: Nacos
- **对象存储**: MinIO
- **定时任务**: XXL-JOB
- **AI 能力**: Spring AI (OpenAI)

## 核心模块

### 1. 订单服务 (order-svc)
- 订单管理：订单的增删改查、状态更新
- 物料管理：物料基础信息维护
- 仓库管理：仓库信息维护
- 退货单管理：退货流程处理
- 订单同步：支持外部 ERP 系统订单数据同步

### 2. 用户服务 (user-svc)
- 用户注册、登录、角色绑定
- 司机管理：司机信息维护
- 定时任务：用户角色同步

### 3. 物流服务 (logistics-svc)
- 物流轨迹记录：记录物流操作信息
- 轨迹追踪：按订单查询物流轨迹
- 订单同步消费：接收 RabbitMQ 订单同步消息

### 4. 文件服务 (file-svc)
- 文件上传、下载、删除
- MinIO 对象存储集成
- 模块关联：支持与业务模块关联存储

### 5. 站点服务 (site-svc)
- 站点管理：物流站点信息维护

### 6. AI 服务 (ai-svc)
- AI 智能客服：基于大语言模型的对话服务
- 知识库管理：支持知识库上传
- 工具集成：日期时间查询、数据查询等

## 快速开始

### 环境要求
- JDK 21+
- Maven 3.8+
- MySQL 8.0+
- Redis
- RabbitMQ
- Nacos
- MinIO

### 配置说明

项目配置采用 Nacos 集中管理，配置文件位于 `nacos-config` 目录：

- `jdbc.yml` - 数据库配置
- `order.yml` - 订单服务配置
- `role.yml` - 角色配置
- `jwt.yml` - JWT 配置

### 导入 Nacos 配置

**方式一：Nacos 控制台手动导入**
登录 Nacos 控制台，进入「配置管理」→「配置列表」，点击「导入配置」按钮，分别导入 `nacos-config` 目录下的配置文件。

**方式二：Nacos Open API 自动导入**
```bash
# 导入 jdbc.yml
curl -X POST "http://localhost:8848/nacos/v1/cs/configs?dataId=jdbc.yml&group=DEFAULT_GROUP&content=$(cat nacos-config/jdbc.yml)"

# 导入 order.yml
curl -X POST "http://localhost:8848/nacos/v1/cs/configs?dataId=order.yml&group=DEFAULT_GROUP&content=$(cat nacos-config/order.yml)"

# 导入 role.yml
curl -X POST "http://localhost:8848/nacos/v1/cs/configs?dataId=role.yml&group=DEFAULT_GROUP&content=$(cat nacos-config/role.yml)"

# 导入 jwt.yml
curl -X POST "http://localhost:8848/nacos/v1/cs/configs?dataId=jwt.yml&group=DEFAULT_GROUP&content=$(cat nacos-config/jwt.yml)"
```

### 数据库初始化

执行 `sql` 目录下的 SQL 脚本：
1. `init.sql` - 初始化数据库表结构
2. `init-data.sql` - 初始化基础数据
3. `tms_logistics_record.sql` - 物流记录表（如需单独创建）

### 编译项目

```bash
mvn clean package -DskipTests
```

### Docker 部署

项目提供了 Docker Compose 一键部署方案：

```bash
docker-compose up -d
```

各服务 Dockerfile 位于对应模块目录下：
- `order-svc/Dockerfile`
- `user-svc/Dockerfile`
- `logistics-svc/Dockerfile`
- `file-svc/Dockerfile`
- `site-svc/Dockerfile`

### 服务端口

| 服务 | HTTP 端口 | RPC 端口 |
|------|-----------|----------|
| order-svc | 8081 | 50051 |
| user-svc | 8082 | - |
| logistics-svc | 8083 | 50053 |
| file-svc | 8085 | 50052 |
| site-svc | 8084 | 50054 |

## API 文档

各服务均集成了 Swagger/OpenAPI，启动服务后可访问：
- order-svc: http://localhost:8081/swagger-ui.html
- user-svc: http://localhost:8082/swagger-ui.html
- logistics-svc: http://localhost:8083/swagger-ui.html
- file-svc: http://localhost:8085/swagger-ui.html
- site-svc: http://localhost:8084/swagger-ui.html
- ai-svc: http://localhost:8086/swagger-ui.html

## 项目结构

```
tms-service/
├── ai-svc/                 # AI 智能服务
├── common/                 # 公共模块
│   └── src/main/java/com/lk/tms/common/
│       ├── ApiResponse.java        # 统一响应
│       ├── PageQuery.java          # 分页查询
│       ├── UserContext.java        # 用户上下文
│       └── autoconfig/             # 自动配置
├── database/               # 数据库公共模块
│   └── src/main/java/com/lk/tms/database/
│       ├── BaseModel.java          # 基础模型
│       └── CommonFieldSetter.java  # 公共字段Setter
├── file-api/               # 文件服务 API
├── file-svc/               # 文件服务实现
├── logistics-svc/          # 物流服务
├── nacos-config/           # Nacos 配置文件
├── order-api/              # 订单服务 API
├── order-svc/              # 订单服务实现
├── site-svc/               # 站点服务
├── sql/                    # 数据库脚本
├── user-api/               # 用户服务 API
└── user-svc/               # 用户服务实现
```

## 核心功能示例

### 订单同步 API
```http
POST /v1/order/sync?appKey=xxx&signature=xxx
Content-Type: application/json

{
  "erpId": "ERP20240101",
  "orderCode": "TMS001",
  "customer": "客户名称",
  "items": [...]
}
```

### 物流轨迹查询
```http
GET /v1/logistics/track/{orderId}
```

### 文件上传
```http
POST /v1/file/uploading
Content-Type: multipart/form-data

file: [文件]
```

## License

本项目仅供学习交流使用。

## 注意事项

1. 首次启动需确保 Nacos、MySQL、Redis、RabbitMQ 等中间件已正常运行
2. 配置文件中的敏感信息请根据实际情况修改
3. 生产环境请妥善保管 `application.yml` 中的密钥配置