package com.zentao.service.impl;

import com.zentao.common.BusinessException;
import com.zentao.common.PageResult;
import com.zentao.dto.StoryDTO;
import com.zentao.entity.Story;
import com.zentao.repository.ProductRepository;
import com.zentao.repository.StoryRepository;
import com.zentao.repository.UserRepository;
import com.zentao.service.StoryService;
import com.zentao.vo.StoryVO;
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
 * 需求服务实现类
 *
 * @author developer
 * @date 2024-01-01
 */
@Service
public class StoryServiceImpl implements StoryService {

    private static final Logger log = LoggerFactory.getLogger(StoryServiceImpl.class);

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Autowired
    private StoryRepository storyRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Story getById(Long id) {
        return storyRepository.findById(id)
                .orElseThrow(() -> new BusinessException("需求不存在"));
    }

    @Override
    public PageResult<StoryVO> list(Long productId, String priority, String status,
                                     Integer pageNum, Integer pageSize) {
        PageRequest pageRequest = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Page<Story> page = storyRepository.findByCondition(productId, priority, status, pageRequest);

        List<StoryVO> voList = page.getContent().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());

        return PageResult.of(voList, page.getTotalElements(), pageNum, pageSize);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Story create(StoryDTO dto, Long createdBy) {
        if (!productRepository.existsById(dto.getProductId())) {
            throw new BusinessException("产品不存在");
        }

        Story story = new Story();
        story.setProductId(dto.getProductId());
        story.setTitle(dto.getTitle());
        story.setDescription(dto.getDescription());
        story.setPriority(dto.getPriority() != null ? dto.getPriority() : "P2");
        story.setStatus(dto.getStatus() != null ? dto.getStatus() : "draft");
        story.setEstimateHours(dto.getEstimateHours());
        story.setAssignedTo(dto.getAssignedTo());
        story.setCreatedBy(createdBy);
        story.setCreateTime(LocalDateTime.now());

        return storyRepository.save(story);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Story update(Long id, StoryDTO dto) {
        Story story = getById(id);
        story.setTitle(dto.getTitle());
        story.setDescription(dto.getDescription());
        story.setPriority(dto.getPriority());
        story.setStatus(dto.getStatus());
        story.setEstimateHours(dto.getEstimateHours());
        story.setAssignedTo(dto.getAssignedTo());
        story.setUpdateTime(LocalDateTime.now());

        return storyRepository.save(story);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        if (!storyRepository.existsById(id)) {
            throw new BusinessException("需求不存在");
        }
        storyRepository.deleteById(id);
    }

    /**
     * 将实体转换为视图对象
     *
     * @param story 需求实体
     * @return 需求视图对象
     */
    private StoryVO convertToVO(Story story) {
        StoryVO vo = new StoryVO();
        vo.setId(story.getId());
        vo.setProductId(story.getProductId());
        vo.setTitle(story.getTitle());
        vo.setDescription(story.getDescription());
        vo.setPriority(story.getPriority());
        vo.setStatus(story.getStatus());
        vo.setEstimateHours(story.getEstimateHours());
        vo.setAssignedTo(story.getAssignedTo());
        vo.setCreatedBy(story.getCreatedBy());

        if (story.getProductId() != null) {
            productRepository.findById(story.getProductId())
                    .ifPresent(product -> vo.setProductName(product.getName()));
        }
        if (story.getAssignedTo() != null) {
            userRepository.findById(story.getAssignedTo())
                    .ifPresent(user -> vo.setAssignedToName(user.getRealName()));
        }
        if (story.getCreatedBy() != null) {
            userRepository.findById(story.getCreatedBy())
                    .ifPresent(user -> vo.setCreatedByName(user.getRealName()));
        }
        if (story.getCreateTime() != null) {
            vo.setCreateTime(story.getCreateTime().format(FORMATTER));
        }
        return vo;
    }
}
