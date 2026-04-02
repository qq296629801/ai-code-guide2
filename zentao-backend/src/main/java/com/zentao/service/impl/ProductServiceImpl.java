package com.zentao.service.impl;

import com.zentao.common.BusinessException;
import com.zentao.common.PageResult;
import com.zentao.dto.ProductDTO;
import com.zentao.entity.Product;
import com.zentao.entity.User;
import com.zentao.repository.ProductRepository;
import com.zentao.repository.UserRepository;
import com.zentao.service.ProductService;
import com.zentao.vo.ProductVO;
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
 * 产品服务实现类
 *
 * @author developer
 * @date 2024-01-01
 */
@Service
public class ProductServiceImpl implements ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductServiceImpl.class);

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Product getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new BusinessException("产品不存在"));
    }

    @Override
    public PageResult<ProductVO> list(String name, String status, Integer pageNum, Integer pageSize) {
        PageRequest pageRequest = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Page<Product> page = productRepository.findByCondition(name, status, pageRequest);

        List<ProductVO> voList = page.getContent().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());

        return PageResult.of(voList, page.getTotalElements(), pageNum, pageSize);
    }

    @Override
    public List<ProductVO> listAll() {
        return productRepository.findAll().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Product create(ProductDTO dto) {
        if (productRepository.existsByCode(dto.getCode())) {
            throw new BusinessException("产品编码已存在");
        }

        Product product = new Product();
        product.setName(dto.getName());
        product.setCode(dto.getCode());
        product.setDescription(dto.getDescription());
        product.setOwnerId(dto.getOwnerId());
        product.setStatus(dto.getStatus() != null ? dto.getStatus() : "active");
        product.setCreateTime(LocalDateTime.now());

        return productRepository.save(product);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Product update(Long id, ProductDTO dto) {
        Product product = getById(id);
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setOwnerId(dto.getOwnerId());
        product.setStatus(dto.getStatus());
        product.setUpdateTime(LocalDateTime.now());

        return productRepository.save(product);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new BusinessException("产品不存在");
        }
        productRepository.deleteById(id);
    }

    /**
     * 将实体转换为视图对象
     *
     * @param product 产品实体
     * @return 产品视图对象
     */
    private ProductVO convertToVO(Product product) {
        ProductVO vo = new ProductVO();
        vo.setId(product.getId());
        vo.setName(product.getName());
        vo.setCode(product.getCode());
        vo.setDescription(product.getDescription());
        vo.setOwnerId(product.getOwnerId());
        vo.setStatus(product.getStatus());
        if (product.getOwnerId() != null) {
            userRepository.findById(product.getOwnerId())
                    .ifPresent(user -> vo.setOwnerName(user.getRealName()));
        }
        if (product.getCreateTime() != null) {
            vo.setCreateTime(product.getCreateTime().format(FORMATTER));
        }
        return vo;
    }
}
