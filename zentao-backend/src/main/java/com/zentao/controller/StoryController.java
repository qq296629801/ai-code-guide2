package com.zentao.controller;

import com.zentao.common.PageResult;
import com.zentao.common.Result;
import com.zentao.dto.StoryDTO;
import com.zentao.service.StoryService;
import com.zentao.vo.StoryVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 需求控制器
 *
 * @author developer
 * @date 2024-01-01
 */
@RestController
@RequestMapping("/api/stories")
public class StoryController {

    @Autowired
    private StoryService storyService;

    /**
     * 分页查询需求列表
     *
     * @param productId 产品ID
     * @param priority  优先级
     * @param status    状态
     * @param pageNum   页码
     * @param pageSize  每页条数
     * @return 分页结果
     */
    @GetMapping
    public Result<PageResult<StoryVO>> list(@RequestParam(required = false) Long productId,
                                             @RequestParam(required = false) String priority,
                                             @RequestParam(required = false) String status,
                                             @RequestParam(defaultValue = "1") Integer pageNum,
                                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<StoryVO> result = storyService.list(productId, priority, status, pageNum, pageSize);
        return Result.success(result);
    }

    /**
     * 根据ID获取需求详情
     *
     * @param id 需求ID
     * @return 需求信息
     */
    @GetMapping("/{id}")
    public Result<StoryVO> getById(@PathVariable Long id) {
        com.zentao.entity.Story story = storyService.getById(id);
        StoryVO vo = new StoryVO();
        vo.setId(story.getId());
        vo.setProductId(story.getProductId());
        vo.setTitle(story.getTitle());
        vo.setDescription(story.getDescription());
        vo.setPriority(story.getPriority());
        vo.setStatus(story.getStatus());
        vo.setEstimateHours(story.getEstimateHours());
        vo.setAssignedTo(story.getAssignedTo());
        vo.setCreatedBy(story.getCreatedBy());
        return Result.success(vo);
    }

    /**
     * 创建需求
     *
     * @param dto 需求参数
     * @return 创建结果
     */
    @PostMapping
    public Result<Void> create(@RequestBody @Validated StoryDTO dto) {
        storyService.create(dto, 1L);
        return Result.success();
    }

    /**
     * 更新需求
     *
     * @param id  需求ID
     * @param dto 需求参数
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody @Validated StoryDTO dto) {
        storyService.update(id, dto);
        return Result.success();
    }

    /**
     * 删除需求
     *
     * @param id 需求ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        storyService.delete(id);
        return Result.success();
    }
}
