# 云选商城 · 企业级架构演示版

> DDD 领域驱动设计 + 多模块分层架构 + 内存造数引擎 + 原生小程序前端骨架
>
> 一套**开箱即看**的电商演示工程：后端无需数据库、无需 Redis、无需任何外部服务，  
> 前端用微信原生 WXML/WXSS/JS搭好分层骨架。  
> 专注于展示企业级应用的代码组织与架构设计能力。

---
## 一、项目定位

**架构展示工程**，核心目标：

1. **展示清晰的架构分层**——后端依赖方向单向、职责边界明确；前端页面 / 接口 / 内核三层分离
2. **展示领域驱动设计落地**——聚合根、值对象、领域事件、仓储模式
3. **展示设计模式的实际应用**——策略、工厂、建造者、发布订阅、依赖倒置
4. **零外部依赖**——后端所有数据由造数引擎在内存中生成，拿来即跑
5. **前端只体现框架**——原生小程序四件套 + 接口契约 + 统一请求通道，业务方法刻意留白

> 说明：本项目是**架构与代码设计**，不是生产系统。  
> 后端业务规则做了合理简化，前端只保留目录结构、接口契约与方法签名，不做真实联调；  
> 重点体现分层思想与可扩展性。页面里的 `// TODO（演示版不实现）` 是**刻意留白**，  
> 用来讲清楚「业务应该落在哪一层」，不是没写完。
---
## 二、技术栈
| 层次    | 技术                                                                     |
| ----- | ---------------------------------------------------------------------- |
| 基础框架  | Spring Boot 3.2.5 / Java 17                                            |
| 构建    | Maven 多模块（本机无 JDK / Maven 时，用 Docker 内的 Maven 镜像编译）                    |
| 领域建模  | DDD 战术建模（Entity / VO / Aggregate / Repository / Domain Event）          |
| 设计模式  | 策略、建造者、工厂、发布订阅、依赖倒置                                                    |
| 数据存储  | 内存仓储（ConcurrentHashMap），可无缝替换为 DB 实现                                   |
| 接口    | RESTful + 统一响应 R<T> + 全局异常 + 链路追踪                                      |
| 小程序前端 | 微信官方原生 WXML / WXSS / JS / JSON，微信开发者工具导入即用                             |
| 前端分层  | `config` / `core` / `api` / `components` / `pages`，统一请求通道 + 事件总线 + 路由表 |
> 前端**不使用** Vue、React、uni-app、Taro，也不是 H5 网页；管理看板同样是原生页面，不依赖 web-view。

---

## 三、模块结构

```
yunxuan-showcase/                    父工程（pom）
├── common/                          通用层：统一响应 R、错误码、异常、分页、工具类
├── domain/                          领域层：实体 / 值对象 / 领域服务 / 领域事件 / 仓储接口
│   └── 零框架依赖，纯业务规则
├── infrastructure/                  基础设施层：内存仓储实现 / 造数引擎 / 事件总线 / Mock 网关
├── application/                     应用层：用例编排 / 事务边界 / 事件处理器
├── interfaces/                      接口层：REST Controller / 全局异常 / 追踪过滤器 / 启动类
│   └── static/index.html            演示控制台（造数数据可视化）
├── miniprogram/                     小程序前端骨架（见第四节）
└── docs/                            架构说明文档
```

**依赖方向**（严格单向，从外向内）：

```
interfaces  →  application  →  domain  ←  infrastructure
                   ↑              ↑
                common  ←──────────┘
```

- `domain` 处于核心，不依赖任何外层
- `infrastructure` 实现 `domain` 定义的仓储接口（依赖倒置）
- `interfaces` 只依赖 `application`，不直接碰仓储

---

## 四、小程序前端（架构骨架）

### 4.1 定位与边界

`miniprogram/` 是给客户看代码结构用的**前端架构骨架**，与后端的造数展示版定位一致：

| 保留               | 不保留                |
| ---------------- | ------------------ |
| 工程配置、页面路由、tabBar | 真实业务数据请求           |
| 分层目录与单向依赖        | 购物车 / 下单 / 支付的业务实现 |
| 接口契约、统一请求通道、响应解包 | 登录态、鉴权刷新的完整逻辑      |
| 自定义组件规范、全局设计令牌   | 复杂交互与动画            |
| 页面生命周期与事件方法签名    | 与后端联调、真机发布         |

技术选型为**微信官方原生 WXML/WXSS/JS/JSON**：每个页面、每个组件严格四件套（`js / json / wxml / wxss`），不引入任何第三方框架或构建工具。

### 4.2 目录结构
```
miniprogram/
├── app.js / app.json / app.wxss     入口 · 全局路由与 tabBar · 设计令牌（CSS 变量）
├── project.config.json              开发者工具工程配置（compileType: miniprogram）
├── sitemap.json
├── config/
│   └── env.js                       环境配置：后端地址、超时、Token Key、USE_MOCK 开关
├── core/                            前端内核层（横切能力）
│   ├── request.js                   统一请求通道：token / 超时 / R<T> 解包 / traceId
│   ├── router.js                    路由表与跳转封装
│   └── event-bus.js                 跨页面事件总线
├── api/                             接口契约层（与后端 Controller 一一对应）
│   ├── auth.js       → /api/auth/**
│   ├── catalog.js    → /api/catalog/**
│   ├── order.js      → /api/orders/**
│   └── admin.js      → /api/admin/**
├── components/                      自定义组件（Component 规范）
│   ├── product-card/                商品卡片：properties / lifetimes / triggerEvent
│   └── section-title/               区块标题
└── pages/                           页面（7 个，每个严格四件套）
    ├── index/        首页        ┐
    ├── category/     分类        │ tabBar
    ├── cart/         购物车      │
    ├── profile/      我的        ┘
    ├── detail/       商品详情（二级页）
    ├── orders/       订单列表（二级页）
    └── admin/        管理看板（原生页面，不用 web-view）