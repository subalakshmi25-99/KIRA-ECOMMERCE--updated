package com.tekpyramid.spring_security.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class EmployeeDTO {

    private String employeeId;
    private String employeeName;
    private String employeeDesignation;
    private String password;

}
