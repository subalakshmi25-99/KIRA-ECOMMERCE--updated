package com.tekPyramid.BookMyDoctor.controller;

import com.tekPyramid.BookMyDoctor.dto.AdminDTO;
import com.tekPyramid.BookMyDoctor.entity.Admin;
import com.tekPyramid.BookMyDoctor.response.ApiResponse;
import com.tekPyramid.BookMyDoctor.service.AdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admins")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @PostMapping
    public ResponseEntity<ApiResponse<AdminDTO>> create(@Valid @RequestBody Admin admin) {
        return ResponseEntity.ok(
                ApiResponse.<AdminDTO>builder()
                        .message("✅ Admin created successfully")
                        .data(adminService.createAdmin(admin))
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AdminDTO>>> getAll() {
        return ResponseEntity.ok(
                ApiResponse.<List<AdminDTO>>builder()
                        .message("✅ All admins fetched successfully")
                        .data(adminService.getAllAdmins())
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AdminDTO>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.<AdminDTO>builder()
                        .message("✅ Admin fetched successfully")
                        .data(adminService.getAdminById(id))
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<AdminDTO>> update(@PathVariable Long id, @RequestBody Admin admin) {
        return ResponseEntity.ok(
                ApiResponse.<AdminDTO>builder()
                        .message("✅ Admin updated successfully")
                        .data(adminService.updateAdmin(id, admin))
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        adminService.deleteAdmin(id);
        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .message("🗑️ Admin deleted successfully")
                        .data("Deleted ID: " + id)
                        .build()
        );
    }
}
