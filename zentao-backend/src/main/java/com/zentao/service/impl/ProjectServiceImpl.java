package com.zentao.service.impl;

import com.zentao.common.BusinessException;
import com.zentao.common.PageResult;
import com.zentao.dto.ProjectDTO;
import com.zentao.entity.Project;
import com.zentao.repository.ProjectRepository;
import com.zentao.repository.UserRepository;
import com.zentao.service.ProjectService;
import com.zentao.vo.ProjectVO;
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
 * 项目服务实现类
 *
 * @author developer
 * @date 2024-01-01
 */
@Service
public class ProjectServiceImpl implements ProjectService {

    private static final Logger log = LoggerFactory.getLogger(ProjectServiceImpl.class);

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Project getById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new BusinessException("项目不存在"));
    }

    @Override
    public PageResult<ProjectVO> list(String name, String status, Integer pageNum, Integer pageSize) {
        PageRequest pageRequest = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Page<Project> page = projectRepository.findByCondition(name, status, pageRequest);

        List<ProjectVO> voList = page.getContent().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());

        return PageResult.of(voList, page.getTotalElements(), pageNum, pageSize);
    }

    @Override
    public List<ProjectVO> listAll() {
        return projectRepository.findAll().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Project create(ProjectDTO dto) {
        if (projectRepository.existsByCode(dto.getCode())) {
            throw new BusinessException("项目编码已存在");
        }

        Project project = new Project();
        project.setName(dto.getName());
        project.setCode(dto.getCode());
        project.setDescription(dto.getDescription());
        project.setStartDate(dto.getStartDate());
        project.setEndDate(dto.getEndDate());
        project.setStatus(dto.getStatus() != null ? dto.getStatus() : "notStarted");
        project.setManagerId(dto.getManagerId());
        project.setCreateTime(LocalDateTime.now());

        return projectRepository.save(project);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Project update(Long id, ProjectDTO dto) {
        Project project = getById(id);
        project.setName(dto.getName());
        project.setDescription(dto.getDescription());
        project.setStartDate(dto.getStartDate());
        project.setEndDate(dto.getEndDate());
        project.setStatus(dto.getStatus());
        project.setManagerId(dto.getManagerId());
        project.setUpdateTime(LocalDateTime.now());

        return projectRepository.save(project);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        if (!projectRepository.existsById(id)) {
            throw new BusinessException("项目不存在");
        }
        projectRepository.deleteById(id);
    }

    /**
     * 将实体转换为视图对象
     *
     * @param project 项目实体
     * @return 项目视图对象
     */
    private ProjectVO convertToVO(Project project) {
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
        if (project.getManagerId() != null) {
            userRepository.findById(project.getManagerId())
                    .ifPresent(user -> vo.setManagerName(user.getRealName()));
        }
        if (project.getCreateTime() != null) {
            vo.setCreateTime(project.getCreateTime().format(FORMATTER));
        }
        return vo;
    }
}
