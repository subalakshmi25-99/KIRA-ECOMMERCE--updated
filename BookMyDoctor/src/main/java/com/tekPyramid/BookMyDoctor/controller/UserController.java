package com.tekPyramid.BookMyDoctor.controller;

import com.tekPyramid.BookMyDoctor.dto.UserDTO;
import com.tekPyramid.BookMyDoctor.entity.User;
import com.tekPyramid.BookMyDoctor.response.ApiResponse;
import com.tekPyramid.BookMyDoctor.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<ApiResponse<UserDTO>> createUser(@Valid @RequestBody User user) {
        return ResponseEntity.ok(
                ApiResponse.<UserDTO>builder()
                        .message("✅ User created successfully")
                        .data(userService.createUser(user))
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserDTO>>> getAllUsers() {
        return ResponseEntity.ok(
                ApiResponse.<List<UserDTO>>builder()
                        .message("✅ All users fetched successfully")
                        .data(userService.getAllUsers())
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDTO>> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.<UserDTO>builder()
                        .message("✅ User fetched successfully")
                        .data(userService.getUserById(id))
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDTO>> updateUser(@PathVariable Long id, @RequestBody User user) {
        return ResponseEntity.ok(
                ApiResponse.<UserDTO>builder()
                        .message("✅ User updated successfully")
                        .data(userService.updateUser(id, user))
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .message("🗑️ User deleted successfully")
                        .data("Deleted ID: " + id)
                        .build()
        );
    }
}
