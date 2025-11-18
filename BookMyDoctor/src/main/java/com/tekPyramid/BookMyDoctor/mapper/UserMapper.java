package com.tekPyramid.BookMyDoctor.mapper;

import com.tekPyramid.BookMyDoctor.dto.UserDTO;
import com.tekPyramid.BookMyDoctor.entity.User;

public class UserMapper {

    public static UserDTO toDTO(User user) {
        if (user == null) return null;

        return UserDTO.builder()
                .userId(user.getUserId())
                .name(user.getName())
                .sex(user.getSex())
                .email(user.getEmail())
                .phone(user.getPhone())
                .username(user.getUsername())
                .roleName(user.getRole() != null ? user.getRole().getRoleName() : null)
                .build();
    }
}
