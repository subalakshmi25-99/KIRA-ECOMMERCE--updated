package com.tekPyramid.BookMyDoctor.mapper;

import com.tekPyramid.BookMyDoctor.dto.AdminDTO;
import com.tekPyramid.BookMyDoctor.entity.Admin;

public class AdminMapper {

    public static AdminDTO toDTO(Admin admin) {
        if (admin == null) return null;
        return AdminDTO.builder()
                .adminId(admin.getAdminId())
                .username(admin.getUsername())
                .email(admin.getEmail())
                .phone(admin.getPhone())
                .status(admin.getStatus())
                .build();
    }

    public static Admin toEntity(AdminDTO dto) {
        if (dto == null) return null;
        return Admin.builder()
                .adminId(dto.getAdminId())
                .username(dto.getUsername())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .status(dto.getStatus())
                .build();
    }
}
