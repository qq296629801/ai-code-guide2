package com.zentao.repository;

import com.zentao.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * 产品数据访问层
 *
 * @author developer
 * @date 2024-01-01
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * 判断产品编码是否已存在
     *
     * @param code 产品编码
     * @return 是否存在
     */
    boolean existsByCode(String code);

    /**
     * 分页查询产品
     *
     * @param name     产品名称（模糊匹配）
     * @param status   状态
     * @param pageable 分页参数
     * @return 分页结果
     */
    @Query("SELECT p FROM Product p WHERE (:name IS NULL OR p.name LIKE CONCAT('%', :name, '%')) "
            + "AND (:status IS NULL OR p.status = :status)")
    Page<Product> findByCondition(@Param("name") String name,
                                  @Param("status") String status,
                                  Pageable pageable);

    /**
     * 统计产品数量
     *
     * @return 产品数量
     */
    long count();
}
