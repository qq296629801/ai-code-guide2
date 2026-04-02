package com.zentao.service.impl;

import com.zentao.common.BusinessException;
import com.zentao.common.PageResult;
import com.zentao.dto.TestCaseDTO;
import com.zentao.entity.TestCase;
import com.zentao.repository.TestCaseRepository;
import com.zentao.service.TestCaseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 测试用例服务实现类
 *
 * @author developer
 * @date 2024-01-01
 */
@Service
public class TestCaseServiceImpl implements TestCaseService {

    private static final Logger log = LoggerFactory.getLogger(TestCaseServiceImpl.class);

    @Autowired
    private TestCaseRepository testCaseRepository;

    @Override
    public TestCase getById(Long id) {
        return testCaseRepository.findById(id)
                .orElseThrow(() -> new BusinessException("测试用例不存在"));
    }

    @Override
    public PageResult<TestCase> list(Long productId, String type, String priority,
                                      Integer pageNum, Integer pageSize) {
        PageRequest pageRequest = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Page<TestCase> page = testCaseRepository.findByCondition(productId, type, priority, pageRequest);

        List<TestCase> content = page.getContent();
        return PageResult.of(content, page.getTotalElements(), pageNum, pageSize);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public TestCase create(TestCaseDTO dto, Long createdBy) {
        TestCase testCase = new TestCase();
        testCase.setProductId(dto.getProductId());
        testCase.setTitle(dto.getTitle());
        testCase.setPrecondition(dto.getPrecondition());
        testCase.setSteps(dto.getSteps());
        testCase.setExpectedResult(dto.getExpectedResult());
        testCase.setType(dto.getType() != null ? dto.getType() : "functional");
        testCase.setPriority(dto.getPriority() != null ? dto.getPriority() : "P2");
        testCase.setStatus(dto.getStatus() != null ? dto.getStatus() : "normal");
        testCase.setCreatedBy(createdBy);
        testCase.setCreateTime(LocalDateTime.now());

        return testCaseRepository.save(testCase);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public TestCase update(Long id, TestCaseDTO dto) {
        TestCase testCase = getById(id);
        testCase.setTitle(dto.getTitle());
        testCase.setPrecondition(dto.getPrecondition());
        testCase.setSteps(dto.getSteps());
        testCase.setExpectedResult(dto.getExpectedResult());
        testCase.setType(dto.getType());
        testCase.setPriority(dto.getPriority());
        testCase.setStatus(dto.getStatus());

        return testCaseRepository.save(testCase);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        if (!testCaseRepository.existsById(id)) {
            throw new BusinessException("测试用例不存在");
        }
        testCaseRepository.deleteById(id);
    }
}
