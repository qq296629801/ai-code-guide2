package com.zentao.service;

import com.zentao.common.PageResult;
import com.zentao.dto.LoginDTO;
import com.zentao.dto.UserDTO;
import com.zentao.entity.User;
import com.zentao.vo.UserVO;

import java.util.List;
import java.util.Map;

/**
 * 用户服务接口
 *
 * @author developer
 * @date 2024-01-01
 */
public interface UserService {

    /**
     * 用户登录
     *
     * @param dto 登录参数
     * @return 包含token的Map
     */
    Map<String, Object> login(LoginDTO dto);

    /**
     * 用户注册
     *
     * @param dto 用户参数
     * @return 用户信息
     */
    User register(UserDTO dto);

    /**
     * 根据ID获取用户
     *
     * @param id 用户ID
     * @return 用户信息
     */
    User getById(Long id);

    /**
     * 分页查询用户
     *
     * @param username 用户名
     * @param status   状态
     * @param pageNum  页码
     * @param pageSize 每页条数
     * @return 分页结果
     */
    PageResult<UserVO> list(String username, Integer status, Integer pageNum, Integer pageSize);

    /**
     * 获取所有用户列表（用于下拉选择）
     *
     * @return 用户列表
     */
    List<UserVO> listAll();

    /**
     * 创建用户
     *
     * @param dto 用户参数
     * @return 用户信息
     */
    User create(UserDTO dto);

    /**
     * 更新用户
     *
     * @param id  用户ID
     * @param dto 用户参数
     * @return 用户信息
     */
    User update(Long id, UserDTO dto);

    /**
     * 删除用户
     *
     * @param id 用户ID
     */
    void delete(Long id);
}
