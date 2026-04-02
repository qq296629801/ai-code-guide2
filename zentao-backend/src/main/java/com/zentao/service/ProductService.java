package com.zentao.service;

import com.zentao.common.PageResult;
import com.zentao.dto.ProductDTO;
import com.zentao.entity.Product;
import com.zentao.vo.ProductVO;

import java.util.List;

/**
 * 产品服务接口
 *
 * @author developer
 * @date 2024-01-01
 */
public interface ProductService {

    /**
     * 根据ID获取产品
     *
     * @param id 产品ID
     * @return 产品信息
     */
    Product getById(Long id);

    /**
     * 分页查询产品
     *
     * @param name     产品名称
     * @param status   状态
     * @param pageNum  页码
     * @param pageSize 每页条数
     * @return 分页结果
     */
    PageResult<ProductVO> list(String name, String status, Integer pageNum, Integer pageSize);

    /**
     * 获取所有产品列表
     *
     * @return 产品列表
     */
    List<ProductVO> listAll();

    /**
     * 创建产品
     *
     * @param dto 产品参数
     * @return 产品信息
     */
    Product create(ProductDTO dto);

    /**
     * 更新产品
     *
     * @param id  产品ID
     * @param dto 产品参数
     * @return 产品信息
     */
    Product update(Long id, ProductDTO dto);

    /**
     * 删除产品
     *
     * @param id 产品ID
     */
    void delete(Long id);
}
