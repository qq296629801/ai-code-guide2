---
name: springboot-backend
description: Spring Boot 后端开发技能，支持 JPA 和 IIDP 平台注解。在编写后端代码时，根据项目使用的技术栈选择正确的注解和写法。适用于 Spring Boot 项目开发、API 设计、数据库操作等场景。
---

# Spring Boot 后端开发规范

## 技术栈识别

在生成代码前，首先确认项目使用的技术框架：

1. **JPA 项目**：使用 JPA/Hibernate 注解（`@Entity`、`@Table`、`@Column` 等）
2. **IIDP 项目**：使用 IIDP 平台专用注解（`@TableEntity`、`@EntityProperty` 等）

## JPA 项目规范

### 实体类定义

```java
import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户实体类
 *
 * @author developer
 * @date 2024-01-01
 */
@Entity
@Table(name = "t_user")
public class User implements Serializable {
    
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "username", length = 50, nullable = false)
    private String username;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "status")
    private Integer status;

    @Column(name = "create_time")
    private LocalDateTime createTime;

    @Column(name = "update_time")
    private LocalDateTime updateTime;

    // Getters and Setters
}
```

### Repository 层

```java
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // 方法命名查询
    Optional<User> findByUsername(String username);
    
    List<User> findByStatus(Integer status);
    
    boolean existsByUsername(String username);

    // JPQL 查询
    @Query("SELECT u FROM User u WHERE u.status = :status AND u.email IS NOT NULL")
    List<User> findActiveUsersWithEmail(@Param("status") Integer status);

    // 原生 SQL 查询
    @Query(value = "SELECT * FROM t_user WHERE create_time > :date", nativeQuery = true)
    List<User> findUsersCreatedAfter(@Param("date") LocalDateTime date);
}
```

### Service 层

```java
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User getById(Long id) {
        return userRepository.findById(id)
            .orElseThrow(() -> new BusinessException("用户不存在"));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public User create(UserDTO dto) {
        // 检查用户名是否已存在
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new BusinessException("用户名已存在");
        }
        
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setStatus(1);
        user.setCreateTime(LocalDateTime.now());
        
        return userRepository.save(user);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public User update(Long id, UserDTO dto) {
        User user = getById(id);
        user.setEmail(dto.getEmail());
        user.setUpdateTime(LocalDateTime.now());
        return userRepository.save(user);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        userRepository.deleteById(id);
    }
}
```

### Controller 层

```java
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public Result<User> getById(@PathVariable Long id) {
        return Result.success(userService.getById(id));
    }

    @GetMapping
    public Result<List<User>> list(@RequestParam(required = false) Integer status) {
        return Result.success(userService.list(status));
    }

    @PostMapping
    public Result<User> create(@RequestBody @Validated UserDTO dto) {
        return Result.success(userService.create(dto));
    }

    @PutMapping("/{id}")
    public Result<User> update(@PathVariable Long id, @RequestBody @Validated UserDTO dto) {
        return Result.success(userService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return Result.success();
    }
}
```

### DTO 与 VO

```java
// DTO - 数据传输对象（接收前端参数）
public class UserDTO {
    @NotBlank(message = "用户名不能为空")
    @Length(max = 50, message = "用户名长度不能超过50")
    private String username;
    
    @Email(message = "邮箱格式不正确")
    @Length(max = 100, message = "邮箱长度不能超过100")
    private String email;
    
    // Getters and Setters
}

// VO - 视图对象（返回给前端）
public class UserVO {
    private Long id;
    private String username;
    private String email;
    private String statusName;
    private String createTime;
    
    // Getters and Setters
}
```

## IIDP 项目规范

> 注意：IIDP 是特定平台，使用平台专用注解和规范。以下为通用模板，具体请参考项目中的 IIDP 文档。

### IIDP 实体类

```java
// IIDP 平台实体类示例（根据实际项目调整）
@TableEntity(tableName = "t_user")
public class UserEntity {
    
    @EntityProperty(name = "id", type = PropertyType.LONG, isPrimaryKey = true)
    private Long id;
    
    @EntityProperty(name = "username", type = PropertyType.STRING, length = 50)
    private String username;
    
    @EntityProperty(name = "email", type = PropertyType.STRING, length = 100)
    private String email;
    
    @EntityProperty(name = "status", type = PropertyType.INTEGER)
    private Integer status;
    
    // Getters and Setters
}
```

### IIDP 服务类

```java
// IIDP 平台服务类示例
@IidpService
public class UserService {
    
    @Autowired
    private IidpDao userDao;
    
    public UserEntity getById(Long id) {
        return userDao.findById(UserEntity.class, id);
    }
    
    @Transactional
    public UserEntity create(UserDTO dto) {
        UserEntity user = new UserEntity();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setStatus(1);
        return userDao.save(user);
    }
}
```

### IIDP 控制器

```java
// IIDP 平台控制器示例
@IidpController
@RequestMapping("/user")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @IidpRequestMapping("/list")
    public Result list(@IidpParam UserQuery query) {
        return Result.success(userService.queryList(query));
    }
    
    @IidpRequestMapping("/save")
    public Result save(@IidpParam UserDTO dto) {
        return Result.success(userService.save(dto));
    }
}
```

## 通用规范

### 统一响应格式

```java
public class Result<T> {
    private Integer code;
    private String message;
    private T data;
    
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage("success");
        result.setData(data);
        return result;
    }
    
    public static <T> Result<T> error(String message) {
        Result<T> result = new Result<>();
        result.setCode(500);
        result.setMessage(message);
        return result;
    }
    
    // Getters and Setters
}
```

### 异常处理

```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(BusinessException.class)
    public Result<Void> handleBusinessException(BusinessException e) {
        return Result.error(e.getMessage());
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Void> handleValidationException(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getFieldErrors().stream()
            .map(FieldError::getDefaultMessage)
            .collect(Collectors.joining(", "));
        return Result.error(message);
    }
    
    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e) {
        log.error("系统异常", e);
        return Result.error("系统异常，请联系管理员");
    }
}
```

### 配置文件

```yaml
# application.yml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/mydb?useUnicode=true&characterEncoding=utf8&useSSL=false
    username: root
    password: ${DB_PASSWORD}
    driver-class-name: com.mysql.cj.jdbc.Driver
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: false
    properties:
      hibernate:
        format_sql: true
        dialect: org.hibernate.dialect.MySQL8Dialect

server:
  port: 8080
  servlet:
    context-path: /api
```

## 分层架构检查清单

生成代码后，请确认：

- [ ] Entity 类是否使用正确的注解（JPA 用 `@Entity`，IIDP 用 `@TableEntity`）
- [ ] Repository 是否继承正确的父类
- [ ] Service 方法是否添加 `@Transactional` 注解
- [ ] Controller 是否有合适的 REST 注解
- [ ] DTO/VO 是否有参数校验注解
- [ ] 异常是否被统一处理