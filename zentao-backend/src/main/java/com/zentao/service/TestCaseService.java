package com.zentao.service;

import com.zentao.common.PageResult;
import com.zentao.dto.TestCaseDTO;
import com.zentao.entity.TestCase;

/**
 * 测试用例服务接口
 *
 * @author developer
 * @date 2024-01-01
 */
public interface TestCaseService {

    /**
     * 根据ID获取测试用例
     *
     * @param id 测试用例ID
     * @return 测试用例信息
     */
    TestCase getById(Long id);

    /**
     * 分页查询测试用例
     *
     * @param productId 产品ID
     * @param type      类型
     * @param priority  优先级
     * @param pageNum   页码
     * @param pageSize  每页条数
     * @return 分页结果
     */
    PageResult<TestCase> list(Long productId, String type, String priority, Integer pageNum, Integer pageSize);

    /**
     * 创建测试用例
     *
     * @param dto       测试用例参数
     * @param createdBy 创建人ID
     * @return 测试用例信息
     */
    TestCase create(TestCaseDTO dto, Long createdBy);

    /**
     * 更新测试用例
     *
     * @param id  测试用例ID
     * @param dto 测试用例参数
     * @return 测试用例信息
     */
    TestCase update(Long id, TestCaseDTO dto);

    /**
     * 删除测试用例
     *
     * @param id 测试用例ID
     */
    void delete(Long id);
}
