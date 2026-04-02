package com.zentao.service;

import com.zentao.entity.Sprint;

import java.util.List;

/**
 * 迭代服务接口
 *
 * @author developer
 * @date 2024-01-01
 */
public interface SprintService {

    /**
     * 根据ID获取迭代
     *
     * @param id 迭代ID
     * @return 迭代信息
     */
    Sprint getById(Long id);

    /**
     * 根据项目ID获取迭代列表
     *
     * @param projectId 项目ID
     * @return 迭代列表
     */
    List<Sprint> listByProjectId(Long projectId);

    /**
     * 创建迭代
     *
     * @param sprint 迭代信息
     * @return 迭代信息
     */
    Sprint create(Sprint sprint);

    /**
     * 更新迭代
     *
     * @param id     迭代ID
     * @param sprint 迭代信息
     * @return 迭代信息
     */
    Sprint update(Long id, Sprint sprint);

    /**
     * 删除迭代
     *
     * @param id 迭代ID
     */
    void delete(Long id);
}
