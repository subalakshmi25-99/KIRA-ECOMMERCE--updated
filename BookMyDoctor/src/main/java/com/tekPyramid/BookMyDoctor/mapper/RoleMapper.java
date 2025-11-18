package com.tekPyramid.BookMyDoctor.mapper;

import com.tekPyramid.BookMyDoctor.dto.RoleDTO;
import com.tekPyramid.BookMyDoctor.entity.Role;

public class RoleMapper {

    public static RoleDTO toDTO(Role role) {
        if (role == null) return null;
        return RoleDTO.builder()
                .roleId(role.getRoleId())
                .roleName(role.getRoleName())
                .build();
    }

    public static Role toEntity(RoleDTO dto) {
        if (dto == null) return null;
        return Role.builder()
                .roleId(dto.getRoleId())
                .roleName(dto.getRoleName())
                .build();
    }
}
