package com.zentao.controller;

import com.zentao.common.PageResult;
import com.zentao.common.Result;
import com.zentao.dto.TestCaseDTO;
import com.zentao.entity.TestCase;
import com.zentao.service.TestCaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 测试用例控制器
 *
 * @author developer
 * @date 2024-01-01
 */
@RestController
@RequestMapping("/api/test-cases")
public class TestCaseController {

    @Autowired
    private TestCaseService testCaseService;

    /**
     * 分页查询测试用例列表
     *
     * @param productId 产品ID
     * @param type      类型
     * @param priority  优先级
     * @param pageNum   页码
     * @param pageSize  每页条数
     * @return 分页结果
     */
    @GetMapping
    public Result<PageResult<TestCase>> list(@RequestParam(required = false) Long productId,
                                              @RequestParam(required = false) String type,
                                              @RequestParam(required = false) String priority,
                                              @RequestParam(defaultValue = "1") Integer pageNum,
                                              @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<TestCase> result = testCaseService.list(productId, type, priority, pageNum, pageSize);
        return Result.success(result);
    }

    /**
     * 根据ID获取测试用例详情
     *
     * @param id 测试用例ID
     * @return 测试用例信息
     */
    @GetMapping("/{id}")
    public Result<TestCase> getById(@PathVariable Long id) {
        TestCase testCase = testCaseService.getById(id);
        return Result.success(testCase);
    }

    /**
     * 创建测试用例
     *
     * @param dto 测试用例参数
     * @return 创建结果
     */
    @PostMapping
    public Result<Void> create(@RequestBody @Validated TestCaseDTO dto) {
        testCaseService.create(dto, 1L);
        return Result.success();
    }

    /**
     * 更新测试用例
     *
     * @param id  测试用例ID
     * @param dto 测试用例参数
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody @Validated TestCaseDTO dto) {
        testCaseService.update(id, dto);
        return Result.success();
    }

    /**
     * 删除测试用例
     *
     * @param id 测试用例ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        testCaseService.delete(id);
        return Result.success();
    }
}
