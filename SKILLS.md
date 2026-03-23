# AI Code Guide - 项目开发技能指南

本项目提供 AI 辅助开发技能文档，帮助 AI 助手更好地理解和遵循项目规范。

## 技术栈

- **后端**: Java 1.8 + Spring Boot + MySQL + Redis
- **前端**: Vue 2 + Element UI
- **规范**: 阿里巴巴 Java 开发手册

## 技能列表

### 1. 编码规范 (java-coding-standards)

基于阿里巴巴 Java 开发手册的编码规范，包括：
- 命名规范（驼峰命名、常量命名等）
- 代码格式（缩进、空格、大括号规则）
- 注释规范（类注释、方法注释、行内注释）
- 异常处理
- 集合处理
- 并发处理
- 数据库规范
- 工程结构

**触发场景**: 生成或重构 Java 代码时

**使用方式**: 参考 `skills/java-coding-standards/SKILL.md`

### 2. 后端框架规范 (springboot-backend)

Spring Boot 后端开发规范，支持 JPA 和 IIDP 平台注解：
- JPA 实体类定义
- Repository 层规范
- Service 层规范
- Controller 层规范
- DTO/VO 定义
- 异常处理
- 配置文件规范

**触发场景**: 编写后端代码时，根据项目技术栈选择正确的注解和写法

**使用方式**: 参考 `skills/springboot-backend/SKILL.md`

### 3. 前端框架规范 (vue2-frontend)

Vue 2 前端开发规范，支持标准 Vue2 和 IIDP 平台 JSON 写法：
- 组件定义规范
- API 接口定义
- 工具函数
- Element UI 组件使用
- IIDP 平台 JSON 配置
- 命名规范

**触发场景**: 编写前端代码时，根据项目技术栈选择正确的组件写法

**使用方式**: 参考 `skills/vue2-frontend/SKILL.md`

### 4. 开发需求模板 (dev-requirements)

需求分析和文档编写模板：
- 产品需求文档 (PRD) 模板
- 竞品分析模板
- 技术调研方案模板
- 项目需求模板

**触发场景**: 编写需求文档、技术方案、竞品分析时

**使用方式**: 参考 `skills/dev-requirements/SKILL.md`

## 快速开始

### AI 助手使用指南

1. **生成 Java 代码时**
   - 首先阅读 `java-coding-standards/SKILL.md` 了解编码规范
   - 然后阅读 `springboot-backend/SKILL.md` 了解框架使用
   - 确认项目使用的是 JPA 还是 IIDP 注解

2. **生成前端代码时**
   - 阅读 `vue2-frontend/SKILL.md` 了解组件规范
   - 确认项目使用的是标准 Vue2 还是 IIDP 平台

3. **编写需求文档时**
   - 阅读 `dev-requirements/SKILL.md` 选择合适的模板
   - 根据实际需求调整模板内容

### 文件结构

```
ai-code-guide2/
├── SKILLS.md                          # 本文件 - 项目开发技能指南
└── skills/
    ├── java-coding-standards/
    │   └── SKILL.md                   # Java 编码规范
    ├── springboot-backend/
    │   └── SKILL.md                   # Spring Boot 后端规范
    ├── vue2-frontend/
    │   └── SKILL.md                   # Vue2 前端规范
    └── dev-requirements/
        └── SKILL.md                   # 开发需求模板
```

## 规范要点速查

### Java 命名规范

| 类型 | 规范 | 示例 |
|------|------|------|
| 类名 | 大驼峰 | `UserService` |
| 方法名 | 小驼峰 | `getUserById` |
| 变量名 | 小驼峰 | `userName` |
| 常量名 | 大写下划线 | `MAX_COUNT` |
| 包名 | 全小写 | `com.company.project` |

### Spring Boot 注解选择

| 项目类型 | 实体注解 | Service 注解 | Controller 注解 |
|----------|----------|--------------|-----------------|
| JPA | `@Entity` | `@Service` | `@RestController` |
| IIDP | `@TableEntity` | `@IidpService` | `@IidpController` |

### Vue2 组件规范

- 组件必须有 `name` 属性
- `data` 必须是函数
- 使用 `scoped` 样式
- 方法以 `handle` 开头表示事件处理

## 贡献指南

如需更新技能文档，请：
1. 修改对应的 `SKILL.md` 文件
2. 更新本文件的版本号
3. 提交时注明更新内容

---

**版本**: v1.0.0
**更新日期**: 2024-01-01
**维护者**: 开发团队