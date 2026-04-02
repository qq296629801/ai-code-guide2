package com.zentao.repository;

import com.zentao.entity.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 任务数据访问层
 *
 * @author developer
 * @date 2024-01-01
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    /**
     * 根据项目ID查找任务列表
     *
     * @param projectId 项目ID
     * @return 任务列表
     */
    List<Task> findByProjectId(Long projectId);

    /**
     * 根据迭代ID查找任务列表
     *
     * @param sprintId 迭代ID
     * @return 任务列表
     */
    List<Task> findBySprintId(Long sprintId);

    /**
     * 根据指派人查找任务列表
     *
     * @param assignedTo 指派人ID
     * @return 任务列表
     */
    List<Task> findByAssignedTo(Long assignedTo);

    /**
     * 分页查询任务
     *
     * @param projectId 项目ID
     * @param sprintId  迭代ID
     * @param status    状态
     * @param pageable  分页参数
     * @return 分页结果
     */
    @Query("SELECT t FROM Task t WHERE (:projectId IS NULL OR t.projectId = :projectId) "
            + "AND (:sprintId IS NULL OR t.sprintId = :sprintId) "
            + "AND (:status IS NULL OR t.status = :status)")
    Page<Task> findByCondition(@Param("projectId") Long projectId,
                                @Param("sprintId") Long sprintId,
                                @Param("status") String status,
                                Pageable pageable);

    /**
     * 统计指派给用户的未完成任务数量
     *
     * @param assignedTo 指派人ID
     * @param status     排除的状态
     * @return 任务数量
     */
    long countByAssignedToAndStatusNot(Long assignedTo, String status);

    /**
     * 根据迭代ID和状态查找任务列表
     *
     * @param sprintId 迭代ID
     * @param status   状态
     * @return 任务列表
     */
    List<Task> findBySprintIdAndStatus(Long sprintId, String status);
}
