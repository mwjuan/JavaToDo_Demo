package com.tododemo.entity;

import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Table;
import javax.validation.constraints.Pattern;

@Data
@Entity
@Table(name = "user")
public class User extends BaseEntity {
//    @Pattern(regexp = "^1\\d{10}$/", message = "user.mobile.invalid")
    public String mobile;
    public String role;
}
