package com.zentao.controller;

import com.zentao.common.Result;
import com.zentao.dto.LoginDTO;
import com.zentao.dto.UserDTO;
import com.zentao.entity.User;
import com.zentao.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 认证控制器
 *
 * @author developer
 * @date 2024-01-01
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    /**
     * 用户登录
     *
     * @param dto 登录参数
     * @return 登录结果（包含token）
     */
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody @Validated LoginDTO dto) {
        Map<String, Object> result = userService.login(dto);
        return Result.success(result);
    }

    /**
     * 用户注册
     *
     * @param dto 用户参数
     * @return 注册结果
     */
    @PostMapping("/register")
    public Result<User> register(@RequestBody @Validated UserDTO dto) {
        User user = userService.register(dto);
        return Result.success(user);
    }

    /**
     * 用户登出
     *
     * @return 登出结果
     */
    @PostMapping("/logout")
    public Result<Void> logout() {
        return Result.success();
    }
}
