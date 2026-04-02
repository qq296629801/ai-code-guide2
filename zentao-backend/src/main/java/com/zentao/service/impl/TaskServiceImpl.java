package com.zentao.service.impl;

import com.zentao.common.BusinessException;
import com.zentao.common.PageResult;
import com.zentao.dto.TaskDTO;
import com.zentao.entity.Task;
import com.zentao.repository.ProjectRepository;
import com.zentao.repository.SprintRepository;
import com.zentao.repository.StoryRepository;
import com.zentao.repository.TaskRepository;
import com.zentao.repository.UserRepository;
import com.zentao.service.TaskService;
import com.zentao.vo.TaskVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 任务服务实现类
 *
 * @author developer
 * @date 2024-01-01
 */
@Service
public class TaskServiceImpl implements TaskService {

    private static final Logger log = LoggerFactory.getLogger(TaskServiceImpl.class);

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private SprintRepository sprintRepository;

    @Autowired
    private StoryRepository storyRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Task getById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new BusinessException("任务不存在"));
    }

    @Override
    public PageResult<TaskVO> list(Long projectId, Long sprintId, String status,
                                    Integer pageNum, Integer pageSize) {
        PageRequest pageRequest = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Page<Task> page = taskRepository.findByCondition(projectId, sprintId, status, pageRequest);

        List<TaskVO> voList = page.getContent().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());

        return PageResult.of(voList, page.getTotalElements(), pageNum, pageSize);
    }

    @Override
    public List<TaskVO> listBySprintId(Long sprintId) {
        return taskRepository.findBySprintId(sprintId).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Task create(TaskDTO dto, Long createdBy) {
        if (!projectRepository.existsById(dto.getProjectId())) {
            throw new BusinessException("项目不存在");
        }

        Task task = new Task();
        task.setProjectId(dto.getProjectId());
        task.setSprintId(dto.getSprintId());
        task.setStoryId(dto.getStoryId());
        task.setName(dto.getName());
        task.setDescription(dto.getDescription());
        task.setType(dto.getType() != null ? dto.getType() : "development");
        task.setPriority(dto.getPriority() != null ? dto.getPriority() : "P2");
        task.setStatus(dto.getStatus() != null ? dto.getStatus() : "notStarted");
        task.setEstimateHours(dto.getEstimateHours());
        task.setConsumedHours(0.0);
        task.setAssignedTo(dto.getAssignedTo());
        task.setCreatedBy(createdBy);
        task.setDeadline(dto.getDeadline());
        task.setCreateTime(LocalDateTime.now());

        return taskRepository.save(task);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Task update(Long id, TaskDTO dto) {
        Task task = getById(id);
        task.setName(dto.getName());
        task.setDescription(dto.getDescription());
        task.setType(dto.getType());
        task.setPriority(dto.getPriority());
        task.setStatus(dto.getStatus());
        task.setEstimateHours(dto.getEstimateHours());
        task.setConsumedHours(dto.getConsumedHours());
        task.setAssignedTo(dto.getAssignedTo());
        task.setSprintId(dto.getSprintId());
        task.setDeadline(dto.getDeadline());
        task.setUpdateTime(LocalDateTime.now());

        return taskRepository.save(task);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new BusinessException("任务不存在");
        }
        taskRepository.deleteById(id);
    }

    /**
     * 将实体转换为视图对象
     *
     * @param task 任务实体
     * @return 任务视图对象
     */
    private TaskVO convertToVO(Task task) {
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

        if (task.getProjectId() != null) {
            projectRepository.findById(task.getProjectId())
                    .ifPresent(project -> vo.setProjectName(project.getName()));
        }
        if (task.getSprintId() != null) {
            sprintRepository.findById(task.getSprintId())
                    .ifPresent(sprint -> vo.setSprintName(sprint.getName()));
        }
        if (task.getStoryId() != null) {
            storyRepository.findById(task.getStoryId())
                    .ifPresent(story -> vo.setStoryTitle(story.getTitle()));
        }
        if (task.getAssignedTo() != null) {
            userRepository.findById(task.getAssignedTo())
                    .ifPresent(user -> vo.setAssignedToName(user.getRealName()));
        }
        if (task.getCreatedBy() != null) {
            userRepository.findById(task.getCreatedBy())
                    .ifPresent(user -> vo.setCreatedByName(user.getRealName()));
        }
        if (task.getDeadline() != null) {
            vo.setDeadline(task.getDeadline().toString());
        }
        if (task.getCreateTime() != null) {
            vo.setCreateTime(task.getCreateTime().format(FORMATTER));
        }
        return vo;
    }
}
