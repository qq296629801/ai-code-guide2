package com.zentao.service;

import com.zentao.common.PageResult;
import com.zentao.dto.ProjectDTO;
import com.zentao.entity.Project;
import com.zentao.vo.ProjectVO;

import java.util.List;

/**
 * 项目服务接口
 *
 * @author developer
 * @date 2024-01-01
 */
public interface ProjectService {

    /**
     * 根据ID获取项目
     *
     * @param id 项目ID
     * @return 项目信息
     */
    Project getById(Long id);

    /**
     * 分页查询项目
     *
     * @param name     项目名称
     * @param status   状态
     * @param pageNum  页码
     * @param pageSize 每页条数
     * @return 分页结果
     */
    PageResult<ProjectVO> list(String name, String status, Integer pageNum, Integer pageSize);

    /**
     * 获取所有项目列表
     *
     * @return 项目列表
     */
    List<ProjectVO> listAll();

    /**
     * 创建项目
     *
     * @param dto 项目参数
     * @return 项目信息
     */
    Project create(ProjectDTO dto);

    /**
     * 更新项目
     *
     * @param id  项目ID
     * @param dto 项目参数
     * @return 项目信息
     */
    Project update(Long id, ProjectDTO dto);

    /**
     * 删除项目
     *
     * @param id 项目ID
     */
    void delete(Long id);
}
