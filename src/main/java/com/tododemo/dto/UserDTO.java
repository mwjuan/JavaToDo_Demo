package com.tododemo.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@ApiModel(description = "user")
@Data
@NoArgsConstructor
public class UserDTO extends BaseDTO {
    @ApiModelProperty("手机号")
    private String mobile;
    @ApiModelProperty("角色")
    private String role;

    public UserDTO(String mobile, String role, Date createdAt, Date updatedAt, Long id) {
        this.mobile = mobile;
        this.role = role;
        this.setCreatedAt(createdAt);
        this.setUpdatedAt(updatedAt);
        this.setId(id);
    }
}
