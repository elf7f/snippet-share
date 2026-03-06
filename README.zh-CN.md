# snippet-share

[English](./README.md)

一个轻量的文本/代码片段分享服务，支持唯一短链、过期控制和查看次数统计。

## 功能特性
- 创建文本/代码片段
- 生成唯一短链接
- 可选过期时间（`10m`、`1h`、`1d`、`7d`、`never`）
- 访问时自动增加查看次数
- 基础参数校验和全局 API 异常处理
- 提供最小化的创建/查看页面

## 技术栈
- Java 17
- Spring Boot 3
- Spring Web + Validation + Data JPA + Thymeleaf
- PostgreSQL（运行时），H2（测试）

## 快速开始
1. 启动数据库：
```bash
docker compose up -d
```

2. 启动应用：
```bash
mvn spring-boot:run
```

3. 访问：
- 首页：`http://localhost:8080/`
- 查看页：`http://localhost:8080/s/{shortCode}`

## API
### 创建片段
`POST /api/snippets`

请求示例：
```json
{
  "title": "Redis缓存击穿总结",
  "content": "缓存击穿是指热点 key 失效瞬间大量请求打到数据库...",
  "language": "text",
  "expireIn": "1d"
}
```

响应（`201`）：
```json
{
  "id": 1,
  "shortCode": "aZ91xK",
  "shareUrl": "/s/aZ91xK",
  "expiresAt": "2026-03-07T10:00:00",
  "createdAt": "2026-03-06T10:00:00"
}
```

### 获取片段
`GET /api/snippets/{shortCode}`

响应（`200`）：
```json
{
  "title": "Redis缓存击穿总结",
  "content": "缓存击穿是指热点 key 失效瞬间大量请求打到数据库...",
  "language": "text",
  "viewCount": 12,
  "createdAt": "2026-03-06T10:00:00",
  "expiresAt": "2026-03-07T10:00:00",
  "expired": false
}
```

过期片段返回 `410 Gone`：
```json
{
  "code": "SNIPPET_EXPIRED",
  "message": "Snippet has expired."
}
```

## 项目结构
- 控制器：[`src/main/java/dev/wenzy/snippetshare/controller`](./src/main/java/dev/wenzy/snippetshare/controller)
- 服务层：[`src/main/java/dev/wenzy/snippetshare/service`](./src/main/java/dev/wenzy/snippetshare/service)
- 仓储层：[`src/main/java/dev/wenzy/snippetshare/repository`](./src/main/java/dev/wenzy/snippetshare/repository)
- 实体层：[`src/main/java/dev/wenzy/snippetshare/model`](./src/main/java/dev/wenzy/snippetshare/model)
- DTO：[`src/main/java/dev/wenzy/snippetshare/dto`](./src/main/java/dev/wenzy/snippetshare/dto)
- 异常处理：[`src/main/java/dev/wenzy/snippetshare/exception`](./src/main/java/dev/wenzy/snippetshare/exception)
- 工具类：[`src/main/java/dev/wenzy/snippetshare/util`](./src/main/java/dev/wenzy/snippetshare/util)
- 页面模板：[`src/main/resources/templates`](./src/main/resources/templates)
- 静态资源：[`src/main/resources/static`](./src/main/resources/static)
- 设计文档：[`docs/plan.md`](./docs/plan.md)

## 路线图
- [x] 创建片段
- [x] 按短码查看片段
- [x] 过期能力
- [x] 查看次数统计
- [ ] 代码高亮
- [ ] 热门片段 Redis 缓存
- [ ] 定时清理过期片段
