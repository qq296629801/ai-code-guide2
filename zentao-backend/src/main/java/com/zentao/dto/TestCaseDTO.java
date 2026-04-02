package com.zentao.dto;

import javax.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;
import java.io.Serializable;

/**
 * 测试用例数据传输对象
 *
 * @author developer
 * @date 2024-01-01
 */
public class TestCaseDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long productId;

    @NotBlank(message = "用例标题不能为空")
    @Length(max = 200, message = "用例标题长度不能超过200")
    private String title;

    private String precondition;

    private String steps;

    private String expectedResult;

    private String type;

    private String priority;

    private String status;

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

    public String getPrecondition() {
        return precondition;
    }

    public void setPrecondition(String precondition) {
        this.precondition = precondition;
    }

    public String getSteps() {
        return steps;
    }

    public void setSteps(String steps) {
        this.steps = steps;
    }

    public String getExpectedResult() {
        return expectedResult;
    }

    public void setExpectedResult(String expectedResult) {
        this.expectedResult = expectedResult;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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
}
