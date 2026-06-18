# Nacos 配置导入说明

## 配置文件列表

| 文件名 | Nacos DataId | Group | 格式 | 使用方 |
|--------|-------------|-------|------|--------|
| `jdbc.yml` | jdbc | DEFAULT_GROUP | YAML | order-svc, user-svc, file-svc, logistics-svc |
| `order.yml` | order | DEFAULT_GROUP | YAML | order-svc |
| `role.yml` | role | DEFAULT_GROUP | YAML | user-svc |
| `jwt.yml` | jwt | DEFAULT_GROUP | YAML | gateway-service |

## 导入方式

### 方式一：Nacos 控制台手动导入

1. 访问 Nacos 控制台: `http://localhost:8848/nacos`
2. 登录（默认账号: nacos / nacos1234）
3. 进入 "配置管理" → "配置列表"
4. 点击 "+" 创建配置：
   - Data ID: 对应上表中的 DataId
   - Group: DEFAULT_GROUP
   - 格式: YAML
   - 配置内容: 复制对应文件内容

### 方式二：Nacos Open API 自动导入

```bash
# 导入 jdbc.yml
curl -X POST "http://localhost:8848/nacos/v1/cs/configs" \
  -d "dataId=jdbc&group=DEFAULT_GROUP&type=yml&content=$(cat jdbc.yml)"

# 导入 order.yml
curl -X POST "http://localhost:8848/nacos/v1/cs/configs" \
  -d "dataId=order&group=DEFAULT_GROUP&type=yml&content=$(cat order.yml)"

# 导入 role.yml
curl -X POST "http://localhost:8848/nacos/v1/cs/configs" \
  -d "dataId=role&group=DEFAULT_GROUP&type=yml&content=$(cat role.yml)"

# 导入 jwt.yml
curl -X POST "http://localhost:8848/nacos/v1/cs/configs" \
  -d "dataId=jwt&group=DEFAULT_GROUP&type=yml&content=$(cat jwt.yml)"
```

## 注意事项

- 各服务的 `application.yml` 中已包含内联默认配置，可以直接启动
- 如需使用 Nacos 配置中心，将 `optional:nacos:xxx` 改为 `nacos:xxx`（去掉 optional 前缀）
- Nacos 配置优先级高于本地 application.yml 配置
