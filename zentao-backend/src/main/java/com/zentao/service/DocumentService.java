package com.zentao.service;

import com.zentao.common.PageResult;
import com.zentao.entity.Document;

/**
 * 文档服务接口
 *
 * @author developer
 * @date 2024-01-01
 */
public interface DocumentService {

    /**
     * 根据ID获取文档
     *
     * @param id 文档ID
     * @return 文档信息
     */
    Document getById(Long id);

    /**
     * 分页查询文档
     *
     * @param title    标题
     * @param type     类型
     * @param pageNum  页码
     * @param pageSize 每页条数
     * @return 分页结果
     */
    PageResult<Document> list(String title, String type, Integer pageNum, Integer pageSize);

    /**
     * 创建文档
     *
     * @param document  文档信息
     * @param createdBy 创建人ID
     * @return 文档信息
     */
    Document create(Document document, Long createdBy);

    /**
     * 更新文档
     *
     * @param id       文档ID
     * @param document 文档信息
     * @return 文档信息
     */
    Document update(Long id, Document document);

    /**
     * 删除文档
     *
     * @param id 文档ID
     */
    void delete(Long id);
}
