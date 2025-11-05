package com.tododemo.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import javax.validation.constraints.Min;
import java.util.Date;

@Data
public class BaseDTO {
    private Long id;
    private Date createdAt;
    private Date updatedAt;
    @Min(1)
    @JsonIgnore
    private Integer pageSize;
    @Min(1)
    @JsonIgnore
    private Integer pageNum;
}
