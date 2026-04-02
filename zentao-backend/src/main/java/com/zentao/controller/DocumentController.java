package com.zentao.controller;

import com.zentao.common.PageResult;
import com.zentao.common.Result;
import com.zentao.entity.Document;
import com.zentao.service.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 文档控制器
 *
 * @author developer
 * @date 2024-01-01
 */
@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    @Autowired
    private DocumentService documentService;

    /**
     * 分页查询文档列表
     *
     * @param title    标题（模糊匹配）
     * @param type     类型
     * @param pageNum  页码
     * @param pageSize 每页条数
     * @return 分页结果
     */
    @GetMapping
    public Result<PageResult<Document>> list(@RequestParam(required = false) String title,
                                              @RequestParam(required = false) String type,
                                              @RequestParam(defaultValue = "1") Integer pageNum,
                                              @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<Document> result = documentService.list(title, type, pageNum, pageSize);
        return Result.success(result);
    }

    /**
     * 根据ID获取文档详情
     *
     * @param id 文档ID
     * @return 文档信息
     */
    @GetMapping("/{id}")
    public Result<Document> getById(@PathVariable Long id) {
        Document document = documentService.getById(id);
        return Result.success(document);
    }

    /**
     * 创建文档
     *
     * @param document 文档信息
     * @return 创建结果
     */
    @PostMapping
    public Result<Void> create(@RequestBody Document document) {
        documentService.create(document, 1L);
        return Result.success();
    }

    /**
     * 更新文档
     *
     * @param id       文档ID
     * @param document 文档信息
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Document document) {
        documentService.update(id, document);
        return Result.success();
    }

    /**
     * 删除文档
     *
     * @param id 文档ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        documentService.delete(id);
        return Result.success();
    }
}
