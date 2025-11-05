package com.tododemo.common;

import com.tododemo.dto.FieldErrorDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class BizException extends RuntimeException {
    private String reason;
    private String message;
    private FieldErrorDTO fieldErrorDTO;

    public BizException(String[] strings) {
        super(strings[0]);
        this.message = strings[1];
        this.fieldErrorDTO = new FieldErrorDTO(strings[0], strings[1]);
    }
}
