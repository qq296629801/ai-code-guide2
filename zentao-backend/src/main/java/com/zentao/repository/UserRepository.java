package com.zentao.repository;

import com.zentao.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 用户数据访问层
 *
 * @author developer
 * @date 2024-01-01
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * 根据用户名查找用户
     *
     * @param username 用户名
     * @return 用户信息
     */
    Optional<User> findByUsername(String username);

    /**
     * 判断用户名是否已存在
     *
     * @param username 用户名
     * @return 是否存在
     */
    boolean existsByUsername(String username);

    /**
     * 根据状态查找用户列表
     *
     * @param status 状态
     * @return 用户列表
     */
    List<User> findByStatus(Integer status);

    /**
     * 分页查询用户
     *
     * @param username 用户名（模糊匹配）
     * @param status   状态
     * @param pageable 分页参数
     * @return 分页结果
     */
    @Query("SELECT u FROM User u WHERE (:username IS NULL OR u.username LIKE CONCAT('%', :username, '%')) "
            + "AND (:status IS NULL OR u.status = :status)")
    Page<User> findByCondition(@Param("username") String username,
                               @Param("status") Integer status,
                               Pageable pageable);
}
