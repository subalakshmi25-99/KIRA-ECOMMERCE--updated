package com.tekPyramid.BookMyDoctor.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String username;
    private String password;
    private String role; // e.g., "ROLE_ADMIN" or "ADMIN"
}
