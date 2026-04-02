package com.zentao.service;

import com.zentao.common.PageResult;
import com.zentao.dto.BugDTO;
import com.zentao.entity.Bug;
import com.zentao.vo.BugVO;

/**
 * Bug服务接口
 *
 * @author developer
 * @date 2024-01-01
 */
public interface BugService {

    /**
     * 根据ID获取Bug
     *
     * @param id Bug ID
     * @return Bug信息
     */
    Bug getById(Long id);

    /**
     * 分页查询Bug
     *
     * @param productId 产品ID
     * @param severity  严重程度
     * @param status    状态
     * @param pageNum   页码
     * @param pageSize  每页条数
     * @return 分页结果
     */
    PageResult<BugVO> list(Long productId, String severity, String status, Integer pageNum, Integer pageSize);

    /**
     * 创建Bug
     *
     * @param dto       Bug参数
     * @param createdBy 创建人ID
     * @return Bug信息
     */
    Bug create(BugDTO dto, Long createdBy);

    /**
     * 更新Bug
     *
     * @param id  Bug ID
     * @param dto Bug参数
     * @return Bug信息
     */
    Bug update(Long id, BugDTO dto);

    /**
     * 解决Bug
     *
     * @param id         Bug ID
     * @param resolution 解决方案
     * @param resolvedBy 解决人ID
     * @return Bug信息
     */
    Bug resolve(Long id, String resolution, Long resolvedBy);

    /**
     * 关闭Bug
     *
     * @param id Bug ID
     * @return Bug信息
     */
    Bug close(Long id);

    /**
     * 删除Bug
     *
     * @param id Bug ID
     */
    void delete(Long id);
}
