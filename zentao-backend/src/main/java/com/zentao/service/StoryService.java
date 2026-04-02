package com.zentao.service;

import com.zentao.common.PageResult;
import com.zentao.dto.StoryDTO;
import com.zentao.entity.Story;
import com.zentao.vo.StoryVO;

/**
 * 需求服务接口
 *
 * @author developer
 * @date 2024-01-01
 */
public interface StoryService {

    /**
     * 根据ID获取需求
     *
     * @param id 需求ID
     * @return 需求信息
     */
    Story getById(Long id);

    /**
     * 分页查询需求
     *
     * @param productId 产品ID
     * @param priority  优先级
     * @param status    状态
     * @param pageNum   页码
     * @param pageSize  每页条数
     * @return 分页结果
     */
    PageResult<StoryVO> list(Long productId, String priority, String status, Integer pageNum, Integer pageSize);

    /**
     * 创建需求
     *
     * @param dto       需求参数
     * @param createdBy 创建人ID
     * @return 需求信息
     */
    Story create(StoryDTO dto, Long createdBy);

    /**
     * 更新需求
     *
     * @param id  需求ID
     * @param dto 需求参数
     * @return 需求信息
     */
    Story update(Long id, StoryDTO dto);

    /**
     * 删除需求
     *
     * @param id 需求ID
     */
    void delete(Long id);
}
