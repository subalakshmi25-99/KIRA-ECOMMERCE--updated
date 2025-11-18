package com.tekPyramid.BookMyDoctor.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminDTO {
    private Long adminId;
    private String username;
    private String email;
    private Long phone;
    private String status;
}
