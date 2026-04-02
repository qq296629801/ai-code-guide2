package com.zentao.repository;

import com.zentao.entity.Sprint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 迭代数据访问层
 *
 * @author developer
 * @date 2024-01-01
 */
@Repository
public interface SprintRepository extends JpaRepository<Sprint, Long> {

    /**
     * 根据项目ID查找迭代列表
     *
     * @param projectId 项目ID
     * @return 迭代列表
     */
    List<Sprint> findByProjectId(Long projectId);

    /**
     * 根据项目ID和状态查找迭代列表
     *
     * @param projectId 项目ID
     * @param status    状态
     * @return 迭代列表
     */
    List<Sprint> findByProjectIdAndStatus(Long projectId, String status);
}
