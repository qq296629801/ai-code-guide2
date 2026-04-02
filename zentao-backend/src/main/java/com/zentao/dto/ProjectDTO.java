package com.zentao.dto;

import javax.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * 项目数据传输对象
 *
 * @author developer
 * @date 2024-01-01
 */
public class ProjectDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "项目名称不能为空")
    @Length(max = 100, message = "项目名称长度不能超过100")
    private String name;

    @NotBlank(message = "项目编码不能为空")
    @Length(max = 50, message = "项目编码长度不能超过50")
    private String code;

    @Length(max = 500, message = "项目描述长度不能超过500")
    private String description;

    private LocalDate startDate;

    private LocalDate endDate;

    private String status;

    private Long managerId;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getManagerId() {
        return managerId;
    }

    public void setManagerId(Long managerId) {
        this.managerId = managerId;
    }
}
