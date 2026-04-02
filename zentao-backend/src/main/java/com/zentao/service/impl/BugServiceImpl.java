package com.zentao.service.impl;

import com.zentao.common.BusinessException;
import com.zentao.common.PageResult;
import com.zentao.dto.BugDTO;
import com.zentao.entity.Bug;
import com.zentao.repository.BugRepository;
import com.zentao.repository.ProductRepository;
import com.zentao.repository.ProjectRepository;
import com.zentao.repository.UserRepository;
import com.zentao.service.BugService;
import com.zentao.vo.BugVO;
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
 * Bug服务实现类
 *
 * @author developer
 * @date 2024-01-01
 */
@Service
public class BugServiceImpl implements BugService {

    private static final Logger log = LoggerFactory.getLogger(BugServiceImpl.class);

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Autowired
    private BugRepository bugRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Bug getById(Long id) {
        return bugRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Bug不存在"));
    }

    @Override
    public PageResult<BugVO> list(Long productId, String severity, String status,
                                   Integer pageNum, Integer pageSize) {
        PageRequest pageRequest = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Page<Bug> page = bugRepository.findByCondition(productId, severity, status, pageRequest);

        List<BugVO> voList = page.getContent().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());

        return PageResult.of(voList, page.getTotalElements(), pageNum, pageSize);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Bug create(BugDTO dto, Long createdBy) {
        Bug bug = new Bug();
        bug.setProductId(dto.getProductId());
        bug.setProjectId(dto.getProjectId());
        bug.setTitle(dto.getTitle());
        bug.setDescription(dto.getDescription());
        bug.setStepsToReproduce(dto.getStepsToReproduce());
        bug.setSeverity(dto.getSeverity() != null ? dto.getSeverity() : "normal");
        bug.setPriority(dto.getPriority() != null ? dto.getPriority() : "P2");
        bug.setStatus("active");
        bug.setAssignedTo(dto.getAssignedTo());
        bug.setCreatedBy(createdBy);
        bug.setCreateTime(LocalDateTime.now());

        return bugRepository.save(bug);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Bug update(Long id, BugDTO dto) {
        Bug bug = getById(id);
        bug.setTitle(dto.getTitle());
        bug.setDescription(dto.getDescription());
        bug.setStepsToReproduce(dto.getStepsToReproduce());
        bug.setSeverity(dto.getSeverity());
        bug.setPriority(dto.getPriority());
        bug.setStatus(dto.getStatus());
        bug.setAssignedTo(dto.getAssignedTo());
        bug.setUpdateTime(LocalDateTime.now());

        return bugRepository.save(bug);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Bug resolve(Long id, String resolution, Long resolvedBy) {
        Bug bug = getById(id);
        bug.setStatus("resolved");
        bug.setResolution(resolution);
        bug.setResolvedBy(resolvedBy);
        bug.setUpdateTime(LocalDateTime.now());

        return bugRepository.save(bug);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Bug close(Long id) {
        Bug bug = getById(id);
        bug.setStatus("closed");
        bug.setUpdateTime(LocalDateTime.now());

        return bugRepository.save(bug);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        if (!bugRepository.existsById(id)) {
            throw new BusinessException("Bug不存在");
        }
        bugRepository.deleteById(id);
    }

    /**
     * 将实体转换为视图对象
     *
     * @param bug Bug实体
     * @return Bug视图对象
     */
    private BugVO convertToVO(Bug bug) {
        BugVO vo = new BugVO();
        vo.setId(bug.getId());
        vo.setProductId(bug.getProductId());
        vo.setProjectId(bug.getProjectId());
        vo.setTitle(bug.getTitle());
        vo.setDescription(bug.getDescription());
        vo.setStepsToReproduce(bug.getStepsToReproduce());
        vo.setSeverity(bug.getSeverity());
        vo.setPriority(bug.getPriority());
        vo.setStatus(bug.getStatus());
        vo.setAssignedTo(bug.getAssignedTo());
        vo.setResolvedBy(bug.getResolvedBy());
        vo.setResolution(bug.getResolution());
        vo.setCreatedBy(bug.getCreatedBy());

        if (bug.getProductId() != null) {
            productRepository.findById(bug.getProductId())
                    .ifPresent(product -> vo.setProductName(product.getName()));
        }
        if (bug.getProjectId() != null) {
            projectRepository.findById(bug.getProjectId())
                    .ifPresent(project -> vo.setProjectName(project.getName()));
        }
        if (bug.getAssignedTo() != null) {
            userRepository.findById(bug.getAssignedTo())
                    .ifPresent(user -> vo.setAssignedToName(user.getRealName()));
        }
        if (bug.getResolvedBy() != null) {
            userRepository.findById(bug.getResolvedBy())
                    .ifPresent(user -> vo.setResolvedByName(user.getRealName()));
        }
        if (bug.getCreatedBy() != null) {
            userRepository.findById(bug.getCreatedBy())
                    .ifPresent(user -> vo.setCreatedByName(user.getRealName()));
        }
        if (bug.getCreateTime() != null) {
            vo.setCreateTime(bug.getCreateTime().format(FORMATTER));
        }
        return vo;
    }
}
