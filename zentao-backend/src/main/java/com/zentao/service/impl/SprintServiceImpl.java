package com.zentao.service.impl;

import com.zentao.common.BusinessException;
import com.zentao.entity.Sprint;
import com.zentao.repository.ProjectRepository;
import com.zentao.repository.SprintRepository;
import com.zentao.service.SprintService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 迭代服务实现类
 *
 * @author developer
 * @date 2024-01-01
 */
@Service
public class SprintServiceImpl implements SprintService {

    private static final Logger log = LoggerFactory.getLogger(SprintServiceImpl.class);

    @Autowired
    private SprintRepository sprintRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Override
    public Sprint getById(Long id) {
        return sprintRepository.findById(id)
                .orElseThrow(() -> new BusinessException("迭代不存在"));
    }

    @Override
    public List<Sprint> listByProjectId(Long projectId) {
        if (!projectRepository.existsById(projectId)) {
            throw new BusinessException("项目不存在");
        }
        return sprintRepository.findByProjectId(projectId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Sprint create(Sprint sprint) {
        if (!projectRepository.existsById(sprint.getProjectId())) {
            throw new BusinessException("项目不存在");
        }
        if (sprint.getStatus() == null) {
            sprint.setStatus("planning");
        }
        sprint.setCreateTime(LocalDateTime.now());
        return sprintRepository.save(sprint);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Sprint update(Long id, Sprint sprint) {
        Sprint existing = getById(id);
        existing.setName(sprint.getName());
        existing.setGoal(sprint.getGoal());
        existing.setStartDate(sprint.getStartDate());
        existing.setEndDate(sprint.getEndDate());
        existing.setStatus(sprint.getStatus());
        return sprintRepository.save(existing);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        if (!sprintRepository.existsById(id)) {
            throw new BusinessException("迭代不存在");
        }
        sprintRepository.deleteById(id);
    }
}
