package com.zentao.repository;

import com.zentao.entity.TestCase;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 测试用例数据访问层
 *
 * @author developer
 * @date 2024-01-01
 */
@Repository
public interface TestCaseRepository extends JpaRepository<TestCase, Long> {

    /**
     * 根据产品ID查找测试用例列表
     *
     * @param productId 产品ID
     * @return 测试用例列表
     */
    List<TestCase> findByProductId(Long productId);

    /**
     * 分页查询测试用例
     *
     * @param productId 产品ID
     * @param type      类型
     * @param priority  优先级
     * @param pageable  分页参数
     * @return 分页结果
     */
    @Query("SELECT tc FROM TestCase tc WHERE (:productId IS NULL OR tc.productId = :productId) "
            + "AND (:type IS NULL OR tc.type = :type) "
            + "AND (:priority IS NULL OR tc.priority = :priority)")
    Page<TestCase> findByCondition(@Param("productId") Long productId,
                                    @Param("type") String type,
                                    @Param("priority") String priority,
                                    Pageable pageable);
}
