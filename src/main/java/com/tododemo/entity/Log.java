package com.tododemo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import java.lang.annotation.Target;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "log")
public class Log extends BaseEntity {
    @NotBlank(message = "log.content.invalid")
    public String content;
    public String type;
//    @NotBlank(message = "log.user.invalid")
    public Long user;
}
