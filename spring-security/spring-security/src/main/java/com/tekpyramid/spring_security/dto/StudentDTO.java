package com.tekpyramid.spring_security.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class StudentDTO {

    private String studentId;
    private String studentName;
    private String studentCourse;
    private String password;

}