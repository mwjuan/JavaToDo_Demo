package com.tododemo.exception;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tododemo.common.BizException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BizException.class)
    public ResponseEntity<String> handleCustomException(BizException e) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        return ResponseEntity.badRequest().body(mapper.writeValueAsString(e.getFieldErrorDTO()));
    }
}
