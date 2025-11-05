package com.tododemo.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import java.util.Date;

@NoArgsConstructor
@Data
@Entity
@Table(name = "task")
public class Task extends BaseEntity {
    @NotBlank(message = "task.content.invalid")
    public String content;
    public Date deadline;
    public Date finishedAt;
    public Long user;
    public String status;
}
