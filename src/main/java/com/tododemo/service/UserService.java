package com.tododemo.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tododemo.common.BizException;
import com.tododemo.common.CurrentLocal;
import com.tododemo.dto.TaskDTO;
import com.tododemo.dto.UserDTO;
import com.tododemo.entity.Task;
import com.tododemo.entity.User;
import com.tododemo.enu.Role;
import com.tododemo.exception.UserErrorException;
import com.tododemo.mapstruct.UserConverter;
import com.tododemo.repository.UserRepository;
import com.tododemo.service.impl.UserServiceImpl;
import com.tododemo.util.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

@Configuration
@Slf4j
@Service
public class UserService implements UserServiceImpl {
    @Autowired
    UserRepository userRepository;
    @Autowired
    LogService logService;
    @Autowired
    JwtUtil jwtUtil;

//    @PostConstruct
//    public void init() {
//        User admin = new User();
//        admin.setMobile("13600000000");
//        admin.setRole(Role.Admin.getRole());
//        admin.setCreatedAt(new Date());
//        userRepository.save(admin);
//
//        User normal1 = new User();
//        normal1.setMobile("13600000001");
//        normal1.setRole(Role.Normal.getRole());
//        normal1.setCreatedAt(new Date());
//        userRepository.save(normal1);
//
//        User normal2 = new User();
//        normal2.setMobile("13600000002");
//        normal2.setRole(Role.Normal.getRole());
//        normal2.setCreatedAt(new Date());
//        userRepository.save(normal2);
//    }

    public void genToken(UserDTO userDTO, HttpServletResponse response) throws IOException {
        logService.info(String.format("UserService receive genToken user: %s", userDTO.toString()));
        String errMsg = null;
        String mobile = userDTO.getMobile();
        if (null == mobile) errMsg = "user mobile invalid";
        userDTO = this.findByMobile(mobile);
        Map<String, String> map = new HashMap<>();
        map.put("mobile", mobile);
        String token = jwtUtil.generateToken(map);
        logService.info("User get token success");
        response.addHeader("Authorization", String.format("Bearer %s", token));
        response.setStatus(HttpStatus.OK.value());

        ObjectMapper objectMapper = new ObjectMapper();
        response.getWriter().println(objectMapper.writeValueAsString(userDTO));

        if (errMsg != null) {
            response.setStatus(HttpStatus.BAD_REQUEST.value());
            response.getWriter().println(errMsg);
            logService.error(errMsg);
        }
    }

    @Override
    public UserDTO findByMobile(String mobile) {
        logService.info(String.format("UserService receive findByMobile mobile: %s", mobile));
        ExampleMatcher matcher = ExampleMatcher.matchingAny()
                .withMatcher("Mobile", ExampleMatcher.GenericPropertyMatchers.exact());

        User user = new User();
        user.setMobile(mobile);
        Example<User> example = Example.of(user, matcher);
        User result = userRepository.findOne(example).get();
        logService.info(String.format("UserService findByMobile mobile: %s success, return %s", mobile, result.toString()));
        UserDTO userDTO = UserConverter.toDto(result);
        return userDTO;
    }

    public Page<UserDTO> findUsers(UserDTO userDTO) {
        UserDTO u = CurrentLocal.getThreadLocal().get();
        log.info(Role.Admin.getRole());
        log.info(u.getRole());
        if (!Role.Admin.getRole().equals(u.getRole())) {
            throw new BizException(UserErrorException.USER_ROLE_ERROR);
        }
        logService.info(String.format("UserService receive findUsers key: %s", userDTO.toString()));
        Pageable pageable = PageRequest.of(userDTO.getPageNum() - 1, userDTO.getPageSize());
        Page<User> userPage = userRepository.findAll(pageable);
        Page<UserDTO> userDTOPage = userPage.map(user ->
                new UserDTO(user.getMobile(), user.getRole(), user.getCreatedAt(), user.getUpdatedAt(), user.getId())
        );
        logService.info(String.format("UserService receive findUsers key: %s success, return %s", userDTO.toString(), userDTOPage.toString()));
        return ResponseEntity.ok(userDTOPage).getBody();
    }
}
