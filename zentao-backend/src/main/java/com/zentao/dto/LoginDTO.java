package com.zentao.dto;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

/**
 * 登录数据传输对象
 *
 * @author developer
 * @date 2024-01-01
 */
public class LoginDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "用户名不能为空")
    private String username;

    @NotBlank(message = "密码不能为空")
    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
