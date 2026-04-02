package com.zentao.controller;

import com.zentao.common.Result;
import com.zentao.entity.Sprint;
import com.zentao.service.SprintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 迭代控制器
 *
 * @author developer
 * @date 2024-01-01
 */
@RestController
@RequestMapping("/api/sprints")
public class SprintController {

    @Autowired
    private SprintService sprintService;

    /**
     * 根据项目ID获取迭代列表
     *
     * @param projectId 项目ID
     * @return 迭代列表
     */
    @GetMapping
    public Result<List<Sprint>> list(@RequestParam Long projectId) {
        List<Sprint> list = sprintService.listByProjectId(projectId);
        return Result.success(list);
    }

    /**
     * 根据ID获取迭代详情
     *
     * @param id 迭代ID
     * @return 迭代信息
     */
    @GetMapping("/{id}")
    public Result<Sprint> getById(@PathVariable Long id) {
        Sprint sprint = sprintService.getById(id);
        return Result.success(sprint);
    }

    /**
     * 创建迭代
     *
     * @param sprint 迭代信息
     * @return 创建结果
     */
    @PostMapping
    public Result<Void> create(@RequestBody Sprint sprint) {
        sprintService.create(sprint);
        return Result.success();
    }

    /**
     * 更新迭代
     *
     * @param id     迭代ID
     * @param sprint 迭代信息
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Sprint sprint) {
        sprintService.update(id, sprint);
        return Result.success();
    }

    /**
     * 删除迭代
     *
     * @param id 迭代ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        sprintService.delete(id);
        return Result.success();
    }
}
