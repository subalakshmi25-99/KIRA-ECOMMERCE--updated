package com.tekPyramid.BookMyDoctor.controller;

import com.tekPyramid.BookMyDoctor.dto.RoleDTO;
import com.tekPyramid.BookMyDoctor.entity.Role;
import com.tekPyramid.BookMyDoctor.response.ApiResponse;
import com.tekPyramid.BookMyDoctor.service.RoleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @PostMapping
    public ResponseEntity<ApiResponse<RoleDTO>> create(@Valid @RequestBody Role role) {
        return ResponseEntity.ok(ApiResponse.<RoleDTO>builder()
                .message("✅ Role created successfully")
                .data(roleService.createRole(role))
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<RoleDTO>>> getAll() {
        return ResponseEntity.ok(ApiResponse.<List<RoleDTO>>builder()
                .message("✅ All roles fetched successfully")
                .data(roleService.getAllRoles())
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RoleDTO>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.<RoleDTO>builder()
                .message("✅ Role fetched successfully")
                .data(roleService.getRoleById(id))
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<RoleDTO>> update(@PathVariable Long id, @Valid @RequestBody Role role) {
        return ResponseEntity.ok(ApiResponse.<RoleDTO>builder()
                .message("✅ Role updated successfully")
                .data(roleService.updateRole(id, role))
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        roleService.deleteRole(id);
        return ResponseEntity.ok(ApiResponse.<String>builder()
                .message("🗑️ Role deleted successfully")
                .data("Deleted Role ID: " + id)
                .build());
    }
}
