package com.tododemo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class FieldErrorDTO {
    private String reason;
    private String message;
}
