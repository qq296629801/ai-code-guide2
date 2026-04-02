package com.zentao.controller;

import com.zentao.common.PageResult;
import com.zentao.common.Result;
import com.zentao.dto.ProjectDTO;
import com.zentao.service.ProjectService;
import com.zentao.vo.ProjectVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 项目控制器
 *
 * @author developer
 * @date 2024-01-01
 */
@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    /**
     * 分页查询项目列表
     *
     * @param name     项目名称（模糊匹配）
     * @param status   状态
     * @param pageNum  页码
     * @param pageSize 每页条数
     * @return 分页结果
     */
    @GetMapping
    public Result<PageResult<ProjectVO>> list(@RequestParam(required = false) String name,
                                               @RequestParam(required = false) String status,
                                               @RequestParam(defaultValue = "1") Integer pageNum,
                                               @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<ProjectVO> result = projectService.list(name, status, pageNum, pageSize);
        return Result.success(result);
    }

    /**
     * 获取所有项目列表
     *
     * @return 项目列表
     */
    @GetMapping("/all")
    public Result<List<ProjectVO>> listAll() {
        return Result.success(projectService.listAll());
    }

    /**
     * 根据ID获取项目详情
     *
     * @param id 项目ID
     * @return 项目信息
     */
    @GetMapping("/{id}")
    public Result<ProjectVO> getById(@PathVariable Long id) {
        com.zentao.entity.Project project = projectService.getById(id);
        ProjectVO vo = new ProjectVO();
        vo.setId(project.getId());
        vo.setName(project.getName());
        vo.setCode(project.getCode());
        vo.setDescription(project.getDescription());
        vo.setStatus(project.getStatus());
        vo.setManagerId(project.getManagerId());
        if (project.getStartDate() != null) {
            vo.setStartDate(project.getStartDate().toString());
        }
        if (project.getEndDate() != null) {
            vo.setEndDate(project.getEndDate().toString());
        }
        return Result.success(vo);
    }

    /**
     * 创建项目
     *
     * @param dto 项目参数
     * @return 创建结果
     */
    @PostMapping
    public Result<Void> create(@RequestBody @Validated ProjectDTO dto) {
        projectService.create(dto);
        return Result.success();
    }

    /**
     * 更新项目
     *
     * @param id  项目ID
     * @param dto 项目参数
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody @Validated ProjectDTO dto) {
        projectService.update(id, dto);
        return Result.success();
    }

    /**
     * 删除项目
     *
     * @param id 项目ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        projectService.delete(id);
        return Result.success();
    }
}
