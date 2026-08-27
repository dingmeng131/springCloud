# 🚀 造梦师社区系统 (Dream Maker Community)

> **项目定位**：基于 Spring Cloud 微服务架构的前后端分离社区论坛平台。系统采用 OAuth2 + JWT 实现分布式认证授权，专为模拟高并发场景设计，全面覆盖用户互动与内容管理等核心业务。

<div align="center">
    <img src="https://img.shields.io/badge/Java-8-orange" alt="Java">
    <img src="https://img.shields.io/badge/Spring%20Boot-2.7-green" alt="Spring Boot">
    <img src="https://img.shields.io/badge/Spring%20Cloud-2021-blue" alt="Spring Cloud">
    <img src="https://img.shields.io/badge/MySQL-8.0-lightblue" alt="MySQL">
    <img src="https://img.shields.io/badge/Redis-6.0-red" alt="Redis">
</div>

## 📖 项目简介

本项目是一个采用微服务架构开发的社区论坛平台，旨在真实模拟互联网高并发业务场景。系统通过前后端分离模式，深度整合了**用户中心、帖子管理、评论互动、API 网关及认证授权**等核心模块。在开发过程中，重点攻克了分布式环境下的统一身份认证、服务高可用保障及数据一致性等关键技术挑战。

## ✨ 核心亮点

- **微服务治理体系**：基于 Eureka 实现服务注册与发现，结合 Ribbon 负载均衡与 Hystrix 熔断降级机制，全方位保障服务的高可用性。
- **分布式安全架构**：设计并落地基于 OAuth2 + JWT 的统一认证授权中心，通过 Zuul 网关层进行统一鉴权拦截，实现无状态认证体系。
- **网关层安全控制**：自定义 `AuthenticationFilter` 实现 JWT Token 校验与白名单机制，通过请求头透传用户身份，有效避免下游服务重复认证。
- **微服务间令牌传递**：基于 Feign 客户端实现 JWT 令牌的透明传递，确保跨服务调用时的安全上下文一致性。
- **数据库性能调优**：针对深分页查询与复杂业务关联场景，进行了深度的 SQL 优化与索引调优。

## 🛠️ 技术架构

### 后端技术栈

- **核心框架**：Spring Boot 2.7 / Spring Cloud 2021 (Eureka, Zuul, Ribbon, Hystrix, Feign)
- **安全认证**：Spring Security OAuth2 / JWT
- **数据存储**：MySQL 8.0 / MyBatis / Redis
- **模板引擎**：Thymeleaf

### 前端技术栈

- Thymeleaf 模板渲染 + 静态资源服务

## 🏗️ 系统架构

系统包含 5 个核心微服务，整体调用链路如下：

```text
用户 → Nginx → API-Gateway(Zuul) → [Auth-Service, BBS-Service, Order-Service]
                                        ↓
                                   Eureka-Server (服务注册与发现)
                                        ↓
                                   MySQL + Redis
```

### 微服务职责说明

| 服务名称 | 端口 | 核心职责 |
|:---|:---|:---|
| Eureka-Server | 8761 | 服务注册与发现中心，维护服务实例目录 |
| API-Gateway | 9000 | 统一流量入口，负责路由转发、JWT 认证及白名单过滤 |
| Auth-Service | 独立端口 | OAuth2 授权服务器，负责用户身份验证和令牌颁发 |
| BBS-Service | 8084 | 社区论坛核心业务，承载帖子管理、用户主页等功能 |
| Order-Service | 独立端口 | 订单服务（预留扩展模块） |

## 📂 项目结构

```text
dream-maker-community
├── eureka-server          # 服务注册与发现中心
├── api-gateway            # API 网关（路由转发 + JWT 认证）
├── auth-service           # 认证授权服务（OAuth2 + JWT）
├── bbs-service            # 社区论坛核心业务服务
├── order-service          # 订单服务（预留扩展）
└── README.md
```

### 模块核心组件

- **`auth-service`**：包含 `OAuth2AuthorizationServerConfig`（令牌颁发）、`SecurityConfig`（安全配置）、`TestController`（健康检查端点）。
- **`api-gateway`**：包含 `GatewaySecurityConfig`（网关安全配置）、`AuthenticationFilter`（JWT 验证过滤器）、`GatewayTestController`（测试端点）。
- **`bbs-service`**：包含 `UserService` / `LoginController`（用户认证）、`DiscussPostService` / `HomeController`（论坛业务）、`WebMvcConfig`（拦截器配置）、`FeignConfig`（Feign 令牌传递）。
- **`eureka-server`**：Eureka 服务器，配置服务注册表与实例清理策略。

## 💾 数据库设计

系统包含 3 张核心数据表，支撑基础业务运转：

### 1. 社区论坛信息表 (`discuss_post`)

存储所有用户发布的帖子信息，记录帖子的完整生命周期。

| 字段 | 类型 | 长度 | 备注 |
|:---|:---|:---|:---|
| id | int | 11 | 主键 |
| user_id | varchar | 45 | 发布者 ID |
| title | varchar | 100 | 帖子标题 |
| content | text | - | 帖子正文内容 |
| type | int | 11 | 帖子业务类型 |
| status | int | 11 | 帖子状态标识 |
| create_time | timestamp | - | 帖子创建时间 |
| comment_count | int | 11 | 帖子评论总数 |
| score | double | - | 帖子评分 |

### 2. 用户表 (`user`)

存储所有注册用户的账户信息和安全相关数据。

| 字段 | 类型 | 长度 | 备注 |
|:---|:---|:---|:---|
| id | int | 11 | 主键 |
| username | varchar | 50 | 用户名 |
| password | varchar | 50 | 密码 |
| salt | varchar | 50 | 密码盐值 |
| email | varchar | 100 | 用户邮箱 |
| type | int | 11 | 用户类型枚举 |
| status | int | 11 | 账号状态枚举 |
| activation_code | varchar | 100 | 账号激活码 |
| header_url | varchar | 200 | 用户头像 URL |
| create_time | timestamp | - | 用户注册时间 |

### 3. 登录凭证表 (`login_ticket`)

实现分布式会话管理的核心表，采用"凭证-状态"模式替代传统 Session 机制。

| 字段 | 类型 | 长度 | 备注 |
|:---|:---|:---|:---|
| id | int | 11 | 主键 |
| user_id | int | 11 | 外键关联 user 表 |
| ticket | varchar | 45 | 核心标识 |
| status | int | 11 | 凭证状态枚举 |
| expired | timestamp | - | 凭证过期时间 |

## 🚀 快速开始

### 环境准备

- JDK 8+
- MySQL 8.0
- Redis 6.0
- Eureka Server（内置，端口 8761）

### 数据库初始化

执行 `sql/init.sql` 脚本，初始化数据库表结构（`discuss_post`、`user`、`login_ticket`）。

### 启动服务

1. 启动 `Eureka-Server`，访问 `http://localhost:8761` 查看服务注册表。
2. 依次启动 `Auth-Service`、`BBS-Service`、`API-Gateway` 等微服务模块。
3. 访问网关地址：`http://localhost:9000`

### 关键配置说明

**网关路由配置 (`api-gateway`)：**

```properties
zuul.routes.auth-service.path=/auth-service/**
zuul.routes.auth-service.serviceId=AUTH-SERVICE
zuul.routes.user-service.path=/user/**
zuul.routes.user-service.serviceId=userService
```

**BBS 服务配置 (`bbs-service`)：**

```properties
server.port=8084
server.servlet.context-path=/bbs

# Ribbon 负载均衡配置
ribbon.eager-load.enabled=true
ribbon.ConnectTimeout=5000
ribbon.ReadTimeout=30000
```

**Eureka 服务治理配置 (`eureka-server`)：**

```properties
server.port=8761

# 服务端每 5 秒主动检查并清理失效的实例
eviction-interval-timer-in-ms=5000

# 关闭自我保护模式，确保注册表快速响应实例状态变化
enable-self-preservaton=false
```

## 📸 功能展示

| 注册页面 | 登录页面 |
|:---:|:---:|
| 用户注册支持邮箱激活机制，注册时生成 5 位随机盐值并使用 MD5 加密密码 | 登录成功后将用户信息存入 ThreadLocal，通过 Cookie 维护会话 |

> **💡 优化建议**：建议在 `images/` 目录下补充 2-3 张核心功能截图（如首页帖子列表、帖子详情页、后台管理页），图文并茂更具说服力。

## 📝 待办事项 (TODO)

- [ ] 引入 Redis 缓存热点数据（帖子列表、评论区），结合 Cache Aside 模式应对缓存穿透与雪崩
- [ ] 引入 Elasticsearch 实现全文检索
- [ ] 优化分库分表策略
- [ ] 补充单元测试覆盖率
- [ ] 将硬编码的白名单配置外部化，支持动态配置
- [ ] 将 `System.out.println` 替换为日志框架（Logback / Log4j2），以提升生产环境性能

## 📄 许可证

本项目仅供学习交流使用。
