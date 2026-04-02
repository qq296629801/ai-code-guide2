package com.zentao.controller;

import com.zentao.common.PageResult;
import com.zentao.common.Result;
import com.zentao.dto.ProductDTO;
import com.zentao.service.ProductService;
import com.zentao.vo.ProductVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 产品控制器
 *
 * @author developer
 * @date 2024-01-01
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    /**
     * 分页查询产品列表
     *
     * @param name     产品名称（模糊匹配）
     * @param status   状态
     * @param pageNum  页码
     * @param pageSize 每页条数
     * @return 分页结果
     */
    @GetMapping
    public Result<PageResult<ProductVO>> list(@RequestParam(required = false) String name,
                                               @RequestParam(required = false) String status,
                                               @RequestParam(defaultValue = "1") Integer pageNum,
                                               @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<ProductVO> result = productService.list(name, status, pageNum, pageSize);
        return Result.success(result);
    }

    /**
     * 获取所有产品列表
     *
     * @return 产品列表
     */
    @GetMapping("/all")
    public Result<List<ProductVO>> listAll() {
        return Result.success(productService.listAll());
    }

    /**
     * 根据ID获取产品详情
     *
     * @param id 产品ID
     * @return 产品信息
     */
    @GetMapping("/{id}")
    public Result<ProductVO> getById(@PathVariable Long id) {
        com.zentao.entity.Product product = productService.getById(id);
        ProductVO vo = new ProductVO();
        vo.setId(product.getId());
        vo.setName(product.getName());
        vo.setCode(product.getCode());
        vo.setDescription(product.getDescription());
        vo.setOwnerId(product.getOwnerId());
        vo.setStatus(product.getStatus());
        return Result.success(vo);
    }

    /**
     * 创建产品
     *
     * @param dto 产品参数
     * @return 创建结果
     */
    @PostMapping
    public Result<Void> create(@RequestBody @Validated ProductDTO dto) {
        productService.create(dto);
        return Result.success();
    }

    /**
     * 更新产品
     *
     * @param id  产品ID
     * @param dto 产品参数
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody @Validated ProductDTO dto) {
        productService.update(id, dto);
        return Result.success();
    }

    /**
     * 删除产品
     *
     * @param id 产品ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return Result.success();
    }
}
