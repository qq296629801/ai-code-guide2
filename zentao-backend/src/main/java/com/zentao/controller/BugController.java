package com.zentao.controller;

import com.zentao.common.PageResult;
import com.zentao.common.Result;
import com.zentao.dto.BugDTO;
import com.zentao.service.BugService;
import com.zentao.vo.BugVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Bug控制器
 *
 * @author developer
 * @date 2024-01-01
 */
@RestController
@RequestMapping("/api/bugs")
public class BugController {

    @Autowired
    private BugService bugService;

    /**
     * 分页查询Bug列表
     *
     * @param productId 产品ID
     * @param severity  严重程度
     * @param status    状态
     * @param pageNum   页码
     * @param pageSize  每页条数
     * @return 分页结果
     */
    @GetMapping
    public Result<PageResult<BugVO>> list(@RequestParam(required = false) Long productId,
                                           @RequestParam(required = false) String severity,
                                           @RequestParam(required = false) String status,
                                           @RequestParam(defaultValue = "1") Integer pageNum,
                                           @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<BugVO> result = bugService.list(productId, severity, status, pageNum, pageSize);
        return Result.success(result);
    }

    /**
     * 根据ID获取Bug详情
     *
     * @param id Bug ID
     * @return Bug信息
     */
    @GetMapping("/{id}")
    public Result<BugVO> getById(@PathVariable Long id) {
        com.zentao.entity.Bug bug = bugService.getById(id);
        BugVO vo = new BugVO();
        vo.setId(bug.getId());
        vo.setProductId(bug.getProductId());
        vo.setProjectId(bug.getProjectId());
        vo.setTitle(bug.getTitle());
        vo.setDescription(bug.getDescription());
        vo.setStepsToReproduce(bug.getStepsToReproduce());
        vo.setSeverity(bug.getSeverity());
        vo.setPriority(bug.getPriority());
        vo.setStatus(bug.getStatus());
        vo.setAssignedTo(bug.getAssignedTo());
        vo.setResolvedBy(bug.getResolvedBy());
        vo.setResolution(bug.getResolution());
        vo.setCreatedBy(bug.getCreatedBy());
        return Result.success(vo);
    }

    /**
     * 创建Bug
     *
     * @param dto Bug参数
     * @return 创建结果
     */
    @PostMapping
    public Result<Void> create(@RequestBody @Validated BugDTO dto) {
        bugService.create(dto, 1L);
        return Result.success();
    }

    /**
     * 更新Bug
     *
     * @param id  Bug ID
     * @param dto Bug参数
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody @Validated BugDTO dto) {
        bugService.update(id, dto);
        return Result.success();
    }

    /**
     * 解决Bug
     *
     * @param id   Bug ID
     * @param body 包含resolution的请求体
     * @return 解决结果
     */
    @PutMapping("/{id}/resolve")
    public Result<Void> resolve(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String resolution = body.get("resolution");
        bugService.resolve(id, resolution, 1L);
        return Result.success();
    }

    /**
     * 关闭Bug
     *
     * @param id Bug ID
     * @return 关闭结果
     */
    @PutMapping("/{id}/close")
    public Result<Void> close(@PathVariable Long id) {
        bugService.close(id);
        return Result.success();
    }

    /**
     * 删除Bug
     *
     * @param id Bug ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        bugService.delete(id);
        return Result.success();
    }
}
