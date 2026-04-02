package com.zentao.controller;

import com.zentao.common.PageResult;
import com.zentao.common.Result;
import com.zentao.dto.TaskDTO;
import com.zentao.service.TaskService;
import com.zentao.vo.TaskVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 任务控制器
 *
 * @author developer
 * @date 2024-01-01
 */
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    /**
     * 分页查询任务列表
     *
     * @param projectId 项目ID
     * @param sprintId  迭代ID
     * @param status    状态
     * @param pageNum   页码
     * @param pageSize  每页条数
     * @return 分页结果
     */
    @GetMapping
    public Result<PageResult<TaskVO>> list(@RequestParam(required = false) Long projectId,
                                            @RequestParam(required = false) Long sprintId,
                                            @RequestParam(required = false) String status,
                                            @RequestParam(defaultValue = "1") Integer pageNum,
                                            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<TaskVO> result = taskService.list(projectId, sprintId, status, pageNum, pageSize);
        return Result.success(result);
    }

    /**
     * 根据迭代ID获取任务列表（看板用）
     *
     * @param sprintId 迭代ID
     * @return 任务列表
     */
    @GetMapping("/board")
    public Result<List<TaskVO>> board(@RequestParam Long sprintId) {
        List<TaskVO> list = taskService.listBySprintId(sprintId);
        return Result.success(list);
    }

    /**
     * 根据ID获取任务详情
     *
     * @param id 任务ID
     * @return 任务信息
     */
    @GetMapping("/{id}")
    public Result<TaskVO> getById(@PathVariable Long id) {
        com.zentao.entity.Task task = taskService.getById(id);
        TaskVO vo = new TaskVO();
        vo.setId(task.getId());
        vo.setProjectId(task.getProjectId());
        vo.setSprintId(task.getSprintId());
        vo.setStoryId(task.getStoryId());
        vo.setName(task.getName());
        vo.setDescription(task.getDescription());
        vo.setType(task.getType());
        vo.setPriority(task.getPriority());
        vo.setStatus(task.getStatus());
        vo.setEstimateHours(task.getEstimateHours());
        vo.setConsumedHours(task.getConsumedHours());
        vo.setAssignedTo(task.getAssignedTo());
        vo.setCreatedBy(task.getCreatedBy());
        return Result.success(vo);
    }

    /**
     * 创建任务
     *
     * @param dto 任务参数
     * @return 创建结果
     */
    @PostMapping
    public Result<Void> create(@RequestBody @Validated TaskDTO dto) {
        taskService.create(dto, 1L);
        return Result.success();
    }

    /**
     * 更新任务
     *
     * @param id  任务ID
     * @param dto 任务参数
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody @Validated TaskDTO dto) {
        taskService.update(id, dto);
        return Result.success();
    }

    /**
     * 删除任务
     *
     * @param id 任务ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        taskService.delete(id);
        return Result.success();
    }
}
