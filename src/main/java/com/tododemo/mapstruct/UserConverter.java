package com.tododemo.mapstruct;

import com.tododemo.dto.UserDTO;
import com.tododemo.entity.User;
import org.modelmapper.ModelMapper;

import java.util.ArrayList;
import java.util.List;

public class UserConverter {
    private static final ModelMapper modelMapper = new ModelMapper();

    public static List<UserDTO> toDtoList(List<User> entity) {

        List<UserDTO> userEntityList = new ArrayList<UserDTO>();
        for (User userEntity : entity) {
            userEntityList.add(modelMapper.map(userEntity, UserDTO.class));
        }

        return userEntityList;
    }

    public static UserDTO toDto(User entity) {
        return modelMapper.map(entity, UserDTO.class);
    }

    public static User toEntity(UserDTO dto) {
        return modelMapper.map(dto, User.class);
    }
}
