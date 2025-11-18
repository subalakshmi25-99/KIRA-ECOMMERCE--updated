package com.tekPyramid.BookMyDoctor.service;

import com.tekPyramid.BookMyDoctor.dto.RoleDTO;
import com.tekPyramid.BookMyDoctor.entity.Role;

import java.util.List;

public interface RoleService {
    RoleDTO createRole(Role role);
    List<RoleDTO> getAllRoles();
    RoleDTO getRoleById(Long id);
    RoleDTO updateRole(Long id, Role role);
    void deleteRole(Long id);
}
