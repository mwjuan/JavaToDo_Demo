package com.tododemo.common;

import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;

public class CustomPage<T> extends PageImpl<T> {
    public CustomPage(List<T> content, Pageable pageable, Long total) {
        super(content, pageable, total);
    }
}
