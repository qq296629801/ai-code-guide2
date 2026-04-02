package com.zentao.service;

import com.zentao.common.PageResult;
import com.zentao.dto.TaskDTO;
import com.zentao.entity.Task;
import com.zentao.vo.TaskVO;

import java.util.List;

/**
 * 任务服务接口
 *
 * @author developer
 * @date 2024-01-01
 */
public interface TaskService {

    /**
     * 根据ID获取任务
     *
     * @param id 任务ID
     * @return 任务信息
     */
    Task getById(Long id);

    /**
     * 分页查询任务
     *
     * @param projectId 项目ID
     * @param sprintId  迭代ID
     * @param status    状态
     * @param pageNum   页码
     * @param pageSize  每页条数
     * @return 分页结果
     */
    PageResult<TaskVO> list(Long projectId, Long sprintId, String status, Integer pageNum, Integer pageSize);

    /**
     * 根据迭代ID获取任务列表（看板用）
     *
     * @param sprintId 迭代ID
     * @return 任务列表
     */
    List<TaskVO> listBySprintId(Long sprintId);

    /**
     * 创建任务
     *
     * @param dto       任务参数
     * @param createdBy 创建人ID
     * @return 任务信息
     */
    Task create(TaskDTO dto, Long createdBy);

    /**
     * 更新任务
     *
     * @param id  任务ID
     * @param dto 任务参数
     * @return 任务信息
     */
    Task update(Long id, TaskDTO dto);

    /**
     * 删除任务
     *
     * @param id 任务ID
     */
    void delete(Long id);
}
