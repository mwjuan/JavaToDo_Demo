package com.tododemo.config;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tododemo.common.BizException;
import com.tododemo.common.CurrentLocal;
import com.tododemo.dto.FieldErrorDTO;
import com.tododemo.dto.UserDTO;
import com.tododemo.service.UserService;
import com.tododemo.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.annotation.PostConstruct;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class JwtInterceptor implements HandlerInterceptor {
    @Autowired
    protected UserService userService;
    private static UserService uService;

    @PostConstruct
    private void init() {
        uService = userService;
    }

    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String value = request.getHeader("Authorization");
        if (null == value) {
            setResponse(response);
            return false;
        }

        String token = value.split("Bearer ")[1];
        try {
            // 验证令牌
            String mobile = JwtUtil.verifyToken(token);
            UserDTO user = uService.findByMobile(mobile);
            CurrentLocal.getThreadLocal().set(user);
            //验证通过，放行请求
            return true;
        } catch (Exception error) {
            setResponse(response);
            return false;
        }
    }

    private void setResponse(HttpServletResponse response) throws IOException {
        FieldErrorDTO fieldErrorDTO = new FieldErrorDTO("user.token.error", "invalid token");
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType("application/json;charset=UTF-8");
        ObjectMapper objectMapper = new ObjectMapper();
        response.getWriter().println(objectMapper.writeValueAsString(fieldErrorDTO));
    }
}

