package com.zentao.repository;

import com.zentao.entity.Bug;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Bug数据访问层
 *
 * @author developer
 * @date 2024-01-01
 */
@Repository
public interface BugRepository extends JpaRepository<Bug, Long> {

    /**
     * 根据产品ID查找Bug列表
     *
     * @param productId 产品ID
     * @return Bug列表
     */
    List<Bug> findByProductId(Long productId);

    /**
     * 根据指派人查找Bug列表
     *
     * @param assignedTo 指派人ID
     * @return Bug列表
     */
    List<Bug> findByAssignedTo(Long assignedTo);

    /**
     * 分页查询Bug
     *
     * @param productId 产品ID
     * @param severity  严重程度
     * @param status    状态
     * @param pageable  分页参数
     * @return 分页结果
     */
    @Query("SELECT b FROM Bug b WHERE (:productId IS NULL OR b.productId = :productId) "
            + "AND (:severity IS NULL OR b.severity = :severity) "
            + "AND (:status IS NULL OR b.status = :status)")
    Page<Bug> findByCondition(@Param("productId") Long productId,
                               @Param("severity") String severity,
                               @Param("status") String status,
                               Pageable pageable);

    /**
     * 统计待处理Bug数量
     *
     * @param status 状态
     * @return Bug数量
     */
    long countByStatus(String status);

    /**
     * 统计指派给用户的未关闭Bug数量
     *
     * @param assignedTo 指派人ID
     * @param status     排除的状态
     * @return Bug数量
     */
    long countByAssignedToAndStatusNot(Long assignedTo, String status);
}
