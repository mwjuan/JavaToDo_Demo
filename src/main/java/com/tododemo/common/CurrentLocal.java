package com.tododemo.common;

import com.tododemo.dto.UserDTO;
import org.springframework.stereotype.Component;

@Component
public class CurrentLocal {
    static private ThreadLocal<UserDTO> threadLocal = new ThreadLocal<>();

    public static ThreadLocal<UserDTO> getThreadLocal() {
        return threadLocal;
    }
}
