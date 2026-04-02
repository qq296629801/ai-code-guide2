package com.zentao.dto;

import javax.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;
import java.io.Serializable;

/**
 * 产品数据传输对象
 *
 * @author developer
 * @date 2024-01-01
 */
public class ProductDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "产品名称不能为空")
    @Length(max = 100, message = "产品名称长度不能超过100")
    private String name;

    @NotBlank(message = "产品编码不能为空")
    @Length(max = 50, message = "产品编码长度不能超过50")
    private String code;

    @Length(max = 500, message = "产品描述长度不能超过500")
    private String description;

    private Long ownerId;

    private String status;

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

    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
