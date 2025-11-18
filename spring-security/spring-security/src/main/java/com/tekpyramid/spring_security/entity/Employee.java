package com.tekpyramid.spring_security.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Entity
public class Employee {

    @Id
    private String employeeId;
    private String employeeName;
    private String employeeDesignation;

}
