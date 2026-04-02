package com.zentao.controller;

import com.zentao.common.PageResult;
import com.zentao.common.Result;
import com.zentao.dto.UserDTO;
import com.zentao.service.UserService;
import com.zentao.vo.UserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户控制器
 *
 * @author developer
 * @date 2024-01-01
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 分页查询用户列表
     *
     * @param username 用户名（模糊匹配）
     * @param status   状态
     * @param pageNum  页码
     * @param pageSize 每页条数
     * @return 分页结果
     */
    @GetMapping
    public Result<PageResult<UserVO>> list(@RequestParam(required = false) String username,
                                            @RequestParam(required = false) Integer status,
                                            @RequestParam(defaultValue = "1") Integer pageNum,
                                            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<UserVO> result = userService.list(username, status, pageNum, pageSize);
        return Result.success(result);
    }

    /**
     * 获取所有用户列表（下拉选择用）
     *
     * @return 用户列表
     */
    @GetMapping("/all")
    public Result<List<UserVO>> listAll() {
        return Result.success(userService.listAll());
    }

    /**
     * 根据ID获取用户详情
     *
     * @param id 用户ID
     * @return 用户信息
     */
    @GetMapping("/{id}")
    public Result<UserVO> getById(@PathVariable Long id) {
        com.zentao.entity.User user = userService.getById(id);
        UserVO vo = new UserVO();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setRealName(user.getRealName());
        vo.setEmail(user.getEmail());
        vo.setPhone(user.getPhone());
        vo.setAvatar(user.getAvatar());
        vo.setRole(user.getRole());
        vo.setStatus(user.getStatus());
        return Result.success(vo);
    }

    /**
     * 创建用户
     *
     * @param dto 用户参数
     * @return 创建结果
     */
    @PostMapping
    public Result<Void> create(@RequestBody @Validated UserDTO dto) {
        userService.create(dto);
        return Result.success();
    }

    /**
     * 更新用户
     *
     * @param id  用户ID
     * @param dto 用户参数
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody @Validated UserDTO dto) {
        userService.update(id, dto);
        return Result.success();
    }

    /**
     * 删除用户
     *
     * @param id 用户ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return Result.success();
    }
}
