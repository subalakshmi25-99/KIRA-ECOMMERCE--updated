package com.tekPyramid.BookMyDoctor.service;

import com.tekPyramid.BookMyDoctor.dto.AdminDTO;
import com.tekPyramid.BookMyDoctor.entity.Admin;

import java.util.List;

public interface AdminService {
    AdminDTO createAdmin(Admin admin);
    List<AdminDTO> getAllAdmins();
    AdminDTO getAdminById(Long id);
    AdminDTO updateAdmin(Long id, Admin admin);
    void deleteAdmin(Long id);
}
