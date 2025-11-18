package com.tekPyramid.BookMyDoctor.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorDTO {
    private Long doctorId;
    private String name;
    private String specialist;
    private String phone;
    private Double rating;
    private LocalDate dob;
    private String email;
    private String username;
}
