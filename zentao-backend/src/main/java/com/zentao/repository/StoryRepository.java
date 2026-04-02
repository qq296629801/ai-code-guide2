package com.zentao.repository;

import com.zentao.entity.Story;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 需求数据访问层
 *
 * @author developer
 * @date 2024-01-01
 */
@Repository
public interface StoryRepository extends JpaRepository<Story, Long> {

    /**
     * 根据产品ID查找需求列表
     *
     * @param productId 产品ID
     * @return 需求列表
     */
    List<Story> findByProductId(Long productId);

    /**
     * 分页查询需求
     *
     * @param productId 产品ID
     * @param priority  优先级
     * @param status    状态
     * @param pageable  分页参数
     * @return 分页结果
     */
    @Query("SELECT s FROM Story s WHERE (:productId IS NULL OR s.productId = :productId) "
            + "AND (:priority IS NULL OR s.priority = :priority) "
            + "AND (:status IS NULL OR s.status = :status)")
    Page<Story> findByCondition(@Param("productId") Long productId,
                                @Param("priority") String priority,
                                @Param("status") String status,
                                Pageable pageable);
}
