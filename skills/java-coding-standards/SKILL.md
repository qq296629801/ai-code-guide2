---
name: java-coding-standards
description: Java 编码规范技能，基于阿里巴巴 Java 开发手册。在生成或重构 Java 代码时，自动遵循命名规范、代码格式、注释规范、异常处理、并发处理等最佳实践。适用于所有 Java/Spring Boot 项目开发场景。
---

# Java 编码规范

基于《阿里巴巴 Java 开发手册》，确保代码质量和一致性。

## 命名规范

### 基本原则

1. **驼峰命名法**
   - 类名：`UpperCamelCase`（如 `UserService`、`OrderController`）
   - 方法名、参数名、成员变量、局部变量：`lowerCamelCase`（如 `getUserById`、`orderList`）
   - 常量名：`UPPER_SNAKE_CASE`（如 `MAX_COUNT`、`DEFAULT_TIMEOUT`）

2. **类命名规则**
   ```
   抽象类: Abstract 或 Base 开头（AbstractUserService）
   异常类: Exception 结尾（BusinessException）
   测试类: Test 结尾（UserServiceTest）
   枚举类: Enum 后缀或 Enum 结尾（UserStatusEnum）
   接口实现类: Impl 后缀（UserServiceImpl）
   ```

3. **包名规范**
   - 全部小写，点分隔符之间有且仅有一个自然语义的英文单词
   - 示例：`com.company.project.module.service`

4. **禁止不规范命名**
   - 禁止使用拼音与英文混合
   - 禁止使用中文命名
   - 禁止使用下划线或美元符号开头（常量除外）

### 示例

```java
// 正确示例
public class UserServiceImpl implements UserService {
    private static final int MAX_RETRY_COUNT = 3;
    private UserRepository userRepository;
    
    public UserInfo getUserById(Long userId) {
        // ...
    }
}

// 错误示例
public class userserviceimpl {  // 类名应大驼峰
    private int max_count;        // 常量应大写下划线
    private String user_name;     // 应驼峰 userName
}
```

## 代码格式

### 缩进与空格

- 使用 4 个空格缩进，禁止使用 Tab
- 运算符两侧各加一个空格
- 逗号后加一个空格

### 大括号规则

```java
// 正确：左大括号前不换行，左大括号后换行
if (condition) {
    doSomething();
}

// 错误：禁止单行代码不加大括号
if (condition) doSomething();  // 禁止
```

### 每行字符数

- 单行字符数限制不超过 120 个
- 超过需要换行，换行原则：
  - 第二行相对第一行缩进 4 个空格
  - 运算符与下文一起换行
  - 方法调用的点符号与下文一起换行

```java
StringBuffer sb = new StringBuffer();
// 超过 120 个字符换行
sb.append("user_id").append("=").append(userId)
    .append("&").append("user_name").append("=").append(userName);
```

## 注释规范

### 类注释

```java
/**
 * 用户服务实现类
 * 处理用户相关的业务逻辑
 *
 * @author zhangsan
 * @date 2024-01-01
 */
public class UserServiceImpl implements UserService {
    // ...
}
```

### 方法注释

```java
/**
 * 根据用户ID获取用户信息
 *
 * @param userId 用户ID
 * @return 用户信息对象
 * @throws BusinessException 用户不存在时抛出
 */
public UserInfo getUserById(Long userId) {
    // ...
}
```

### 行内注释

```java
// 单行注释：使用双斜杠，注释符与注释内容之间有一个空格
int result = calculate(a, b);

/* 多行注释：用于较长的说明
 * 第二行内容
 */
```

## 异常处理

### 禁止捕获异常后不做处理

```java
// 错误示例：捕获后静默处理
try {
    doSomething();
} catch (Exception e) {
    // 什么都不做 - 禁止
}

// 正确示例：记录日志或抛出
try {
    doSomething();
} catch (Exception e) {
    log.error("操作失败", e);
    throw new BusinessException("操作失败: " + e.getMessage());
}
```

### 异常命名

```java
// 业务异常
public class BusinessException extends RuntimeException {
    private String code;
    private String message;
}

// 系统异常
public class SystemException extends RuntimeException {
    // ...
}
```

## 集合处理

### 集合初始化指定容量

```java
// 正确：指定初始容量
List<String> list = new ArrayList<>(16);
Map<String, Object> map = new HashMap<>(32);

// 错误：未指定容量
List<String> list = new ArrayList<>();
```

### 遍历删除使用迭代器

```java
// 正确：使用迭代器
Iterator<String> iterator = list.iterator();
while (iterator.hasNext()) {
    if (condition) {
        iterator.remove();
    }
}

// 错误：foreach 循环删除
for (String item : list) {
    if (condition) {
        list.remove(item); // ConcurrentModificationException
    }
}
```

## 并发处理

### 线程池创建

```java
// 正确：使用 ThreadPoolExecutor 创建
ThreadPoolExecutor executor = new ThreadPoolExecutor(
    5,                      // corePoolSize
    10,                     // maximumPoolSize
    60L,                    // keepAliveTime
    TimeUnit.SECONDS,       // unit
    new LinkedBlockingQueue<>(100),  // workQueue
    new ThreadFactoryBuilder().setNameFormat("worker-%d").build(),
    new ThreadPoolExecutor.CallerRunsPolicy()
);

// 错误：禁止使用 Executors 创建线程池
ExecutorService executor = Executors.newFixedThreadPool(10); // 禁止
```

### 锁的使用

```java
// 正确：使用 try-finally 确保锁释放
Lock lock = new ReentrantLock();
lock.lock();
try {
    doSomething();
} finally {
    lock.unlock();
}
```

## 数据库规范

### SQL 语句

```java
// 正确：使用参数绑定
@Query("SELECT u FROM User u WHERE u.status = :status")
List<User> findByStatus(@Param("status") Integer status);

// 错误：SQL 拼接（SQL 注入风险）
String sql = "SELECT * FROM user WHERE id = " + userId; // 禁止
```

### 表命名

- 表名使用小写字母或数字，禁止数字开头
- 表名使用下划线分隔：`user_info`、`order_detail`
- 主键索引命名为 `pk_字段名`，唯一索引 `uk_字段名`，普通索引 `idx_字段名`

## 工程结构

### 分层领域模型规约

```
├── controller/     # 控制层，处理请求响应
├── service/        # 业务逻辑层
├── repository/     # 数据访问层（DAO）
├── entity/         # 数据库实体对象
├── dto/            # 数据传输对象
├── vo/             # 视图对象
└── util/           # 工具类
```

### 类命名后缀规约

| 层级 | 命名后缀 | 示例 |
|------|----------|------|
| Controller 层 | Controller | UserController |
| Service 层 | Service | UserService |
| Service 实现类 | ServiceImpl | UserServiceImpl |
| DAO 层 | Repository/Dao | UserRepository |
| 实体类 | Entity 或无后缀 | User / UserEntity |
| DTO | DTO | UserDTO |
| VO | VO | UserVO |

## 常见问题检查清单

生成代码后，请自检以下项目：

- [ ] 类名、方法名、变量名是否遵循驼峰命名
- [ ] 常量是否使用大写下划线命名
- [ ] 是否有不必要的空行或注释
- [ ] 异常是否被正确处理（不静默捕获）
- [ ] 集合初始化是否指定容量
- [ ] 线程池是否使用 ThreadPoolExecutor 创建
- [ ] SQL 是否使用参数绑定而非字符串拼接