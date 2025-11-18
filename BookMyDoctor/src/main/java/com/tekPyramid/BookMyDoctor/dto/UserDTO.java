package com.tekPyramid.BookMyDoctor.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {
    private Long userId;
    private String name;
    private String sex;
    private String email;
    private Long phone;
    private String username;
    private String roleName;
}
