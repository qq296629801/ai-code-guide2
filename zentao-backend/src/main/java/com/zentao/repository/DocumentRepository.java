package com.zentao.repository;

import com.zentao.entity.Document;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 文档数据访问层
 *
 * @author developer
 * @date 2024-01-01
 */
@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {

    /**
     * 根据项目ID查找文档列表
     *
     * @param projectId 项目ID
     * @return 文档列表
     */
    List<Document> findByProjectId(Long projectId);

    /**
     * 根据产品ID查找文档列表
     *
     * @param productId 产品ID
     * @return 文档列表
     */
    List<Document> findByProductId(Long productId);

    /**
     * 分页查询文档
     *
     * @param title    标题（模糊匹配）
     * @param type     类型
     * @param pageable 分页参数
     * @return 分页结果
     */
    @Query("SELECT d FROM Document d WHERE (:title IS NULL OR d.title LIKE CONCAT('%', :title, '%')) "
            + "AND (:type IS NULL OR d.type = :type)")
    Page<Document> findByCondition(@Param("title") String title,
                                    @Param("type") String type,
                                    Pageable pageable);
}
