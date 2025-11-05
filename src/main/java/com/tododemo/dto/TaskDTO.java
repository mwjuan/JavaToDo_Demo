package com.tododemo.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@ApiModel(description = "task")
@Data
@NoArgsConstructor
public class TaskDTO extends BaseDTO {
    @ApiModelProperty("内容")
    private String content;
    @ApiModelProperty("截止时间")
    private Date deadline;
    @ApiModelProperty("完成时间")
    private Date finishedAt;
    @ApiModelProperty("用户")
    private Long user;
    @ApiModelProperty("状态")
    private String status;

    public TaskDTO(Long userId, Long id, String content, Date deadline, Date finishedAt, String status, Date createdAt, Date updatedAt) {
        this.user = userId;
        this.content = content;
        this.deadline = deadline;
        this.finishedAt = finishedAt;
        this.setCreatedAt(createdAt);
        this.setUpdatedAt(updatedAt);
        this.setId(id);
        this.status = status;
    }
}
