package com.tekPyramid.BookMyDoctor.controller;

import com.tekPyramid.BookMyDoctor.dto.*;
import com.tekPyramid.BookMyDoctor.entity.AppUser;
import com.tekPyramid.BookMyDoctor.entity.Role;
import com.tekPyramid.BookMyDoctor.repository.*;
import com.tekPyramid.BookMyDoctor.response.ApiResponse;
import com.tekPyramid.BookMyDoctor.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AppUserRepository appUserRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final com.tekPyramid.BookMyDoctor.serviceimpl.UserDetailsServiceImpl userDetailsService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<String>> register(@RequestBody RegisterRequest request) {
        Role role = roleRepository.findByRoleName(request.getRole())
                .orElseThrow(() -> new RuntimeException("Invalid role: " + request.getRole()));

        AppUser user = AppUser.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .roles(java.util.List.of(role))
                .build();

        appUserRepository.save(user);

        return ResponseEntity.ok(ApiResponse.<String>builder()
                .message("✅ Registered successfully with role " + request.getRole())
                .data(user.getUsername())
                .build());
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<JwtResponse>> login(@RequestBody LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
        String token = jwtUtil.generateToken(userDetails.getUsername());

        String role = userDetails.getAuthorities().stream().findFirst().map(Object::toString).orElse("UNKNOWN");

        JwtResponse jwtResponse = JwtResponse.builder()
                .token(token)
                .username(userDetails.getUsername())
                .role(role)
                .build();

        return ResponseEntity.ok(ApiResponse.<JwtResponse>builder()
                .message("✅ Login successful")
                .token(token)
                .data(jwtResponse)
                .build());
    }
}
