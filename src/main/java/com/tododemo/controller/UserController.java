package com.tododemo.controller;

import com.tododemo.dto.UserDTO;
import com.tododemo.service.LogService;
import com.tododemo.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Api(tags = "用户")
@RestController
public class UserController {
    @Autowired
    UserService userService;
    @Autowired
    LogService logService;

    @ApiOperation(value = "普通用户登录")
    @PostMapping("/oauth/token")
    private void normalGenToken(@RequestBody UserDTO userDTO, HttpServletResponse response) throws IOException {
        logService.info(String.format("Receive request: POST /oauth/token, body: %s", userDTO.toString()));
        userService.genToken(userDTO, response);
    }

    @ApiOperation(value = "管理员登录")
    @PostMapping("/admin/token")
    private void adminGenToken(@RequestBody UserDTO userDTO, HttpServletResponse response) throws IOException {
        logService.info(String.format("Receive request: POST /admin/token, body: %s", userDTO.toString()));
        userService.genToken(userDTO, response);
    }

    @ApiOperation(value = "获取用户列表")
    @GetMapping("/admin/users")
    private Page<UserDTO> getUsers(@Validated UserDTO userDTO) {
        logService.info(String.format("Receive request: GET /admin/users, key: %s", userDTO.toString()));
        Page<UserDTO> usersDTO = userService.findUsers(userDTO);
        logService.info(String.format("Send response: GET /admin/users, key: %s, body: %s", userDTO.toString(), usersDTO.toString()));
        return usersDTO;
    }
}
