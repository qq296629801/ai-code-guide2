package com.zentao.service.impl;

import com.zentao.common.BusinessException;
import com.zentao.common.PageResult;
import com.zentao.entity.Document;
import com.zentao.repository.DocumentRepository;
import com.zentao.service.DocumentService;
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
 * 文档服务实现类
 *
 * @author developer
 * @date 2024-01-01
 */
@Service
public class DocumentServiceImpl implements DocumentService {

    private static final Logger log = LoggerFactory.getLogger(DocumentServiceImpl.class);

    @Autowired
    private DocumentRepository documentRepository;

    @Override
    public Document getById(Long id) {
        return documentRepository.findById(id)
                .orElseThrow(() -> new BusinessException("文档不存在"));
    }

    @Override
    public PageResult<Document> list(String title, String type, Integer pageNum, Integer pageSize) {
        PageRequest pageRequest = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Page<Document> page = documentRepository.findByCondition(title, type, pageRequest);

        List<Document> content = page.getContent();
        return PageResult.of(content, page.getTotalElements(), pageNum, pageSize);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Document create(Document document, Long createdBy) {
        document.setCreatedBy(createdBy);
        document.setCreateTime(LocalDateTime.now());
        return documentRepository.save(document);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Document update(Long id, Document document) {
        Document existing = getById(id);
        existing.setTitle(document.getTitle());
        existing.setContent(document.getContent());
        existing.setType(document.getType());
        existing.setProjectId(document.getProjectId());
        existing.setProductId(document.getProductId());
        existing.setUpdateTime(LocalDateTime.now());

        return documentRepository.save(existing);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        if (!documentRepository.existsById(id)) {
            throw new BusinessException("文档不存在");
        }
        documentRepository.deleteById(id);
    }
}
