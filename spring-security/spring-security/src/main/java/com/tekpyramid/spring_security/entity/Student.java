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
public class Student {
    @Id
    private String studentId;
    private String studentName;
    private String studentCourse;
}
