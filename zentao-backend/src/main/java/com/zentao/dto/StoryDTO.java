package com.zentao.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;
import java.io.Serializable;

/**
 * 需求数据传输对象
 *
 * @author developer
 * @date 2024-01-01
 */
public class StoryDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull(message = "产品ID不能为空")
    private Long productId;

    @NotBlank(message = "需求标题不能为空")
    @Length(max = 200, message = "需求标题长度不能超过200")
    private String title;

    private String description;

    private String priority;

    private String status;

    private Double estimateHours;

    private Long assignedTo;

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getEstimateHours() {
        return estimateHours;
    }

    public void setEstimateHours(Double estimateHours) {
        this.estimateHours = estimateHours;
    }

    public Long getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(Long assignedTo) {
        this.assignedTo = assignedTo;
    }
}
