package com.tododemo.service.impl;

import com.tododemo.dto.UserDTO;

public interface UserServiceImpl {
    UserDTO findByMobile(String mobile);
}
