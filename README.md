# 禅道项目管理系统

基于 Spring Boot + Vue 2 + Element UI 的禅道风格项目管理系统。

## 技术栈

### 后端
- Java 1.8
- Spring Boot 2.7.18
- Spring Data JPA (Hibernate)
- MySQL 8.0
- Redis
- JWT 认证

### 前端
- Vue 2.7
- Element UI 2.15
- Vuex 3.x
- Vue Router 3.x
- Axios

## 项目结构

```
├── zentao-backend/          # 后端项目
│   ├── src/main/java/com/zentao/
│   │   ├── config/          # 配置类（CORS、Redis、Security）
│   │   ├── common/          # 通用类（Result、PageResult、异常处理）
│   │   ├── entity/          # JPA 实体类
│   │   ├── repository/      # 数据访问层
│   │   ├── service/         # 业务逻辑层
│   │   ├── controller/      # 控制器层
│   │   ├── dto/             # 数据传输对象
│   │   └── vo/              # 视图对象
│   └── src/main/resources/  # 配置文件
├── zentao-frontend/         # 前端项目
│   ├── src/
│   │   ├── api/             # API 接口定义
│   │   ├── components/      # 公共组件
│   │   ├── router/          # 路由配置
│   │   ├── store/           # Vuex 状态管理
│   │   ├── utils/           # 工具函数
│   │   └── views/           # 页面组件
│   └── public/              # 静态资源
└── skills/                  # 开发规范文档
```

## 功能模块

- **仪表盘**：项目概览、待办任务、Bug 统计
- **产品管理**：产品 CRUD、需求管理
- **项目管理**：项目 CRUD、迭代看板、任务管理
- **质量管理**：Bug 管理（状态流转：激活→确认→解决→关闭）、测试用例、测试任务
- **文档管理**：需求文档、设计文档、接口文档、使用手册
- **系统管理**：用户管理、角色管理

## 快速开始

### 环境要求

- JDK 1.8+
- Maven 3.6+
- Node.js 14+
- MySQL 8.0
- Redis

### 数据库初始化

创建 MySQL 数据库：

```sql
CREATE DATABASE zentao DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

项目使用 JPA 的 `ddl-auto: update`，首次启动会自动创建表结构。

### 后端启动

```bash
cd zentao-backend

# 设置数据库密码环境变量
export DB_PASSWORD=your_password

# 启动后端服务
mvn spring-boot:run
```

后端服务默认运行在 `http://localhost:8080`。

### 前端启动

```bash
cd zentao-frontend

# 安装依赖
npm install

# 启动开发服务器
npm run serve
```

前端服务默认运行在 `http://localhost:8081`，开发模式下 API 请求会代理到后端 `http://localhost:8080`。

### 构建生产版本

```bash
# 后端打包
cd zentao-backend
mvn clean package -DskipTests

# 前端打包
cd zentao-frontend
npm run build
```

## API 接口

| 模块   | 路径              | 说明       |
| ------ | ----------------- | ---------- |
| 认证   | /api/auth         | 登录/注册/登出 |
| 用户   | /api/users        | 用户管理   |
| 产品   | /api/products     | 产品管理   |
| 需求   | /api/stories      | 需求管理   |
| 项目   | /api/projects     | 项目管理   |
| 迭代   | /api/sprints      | 迭代管理   |
| 任务   | /api/tasks        | 任务管理   |
| Bug    | /api/bugs         | Bug 管理   |
| 测试用例 | /api/test-cases | 测试用例管理 |
| 文档   | /api/documents    | 文档管理   |

## 开发规范

本项目严格遵循 `skills/` 目录下定义的开发规范：

- **Java 编码规范**：`skills/java-coding-standards/SKILL.md`
- **Spring Boot 后端规范**：`skills/springboot-backend/SKILL.md`
- **Vue 2 前端规范**：`skills/vue2-frontend/SKILL.md`
