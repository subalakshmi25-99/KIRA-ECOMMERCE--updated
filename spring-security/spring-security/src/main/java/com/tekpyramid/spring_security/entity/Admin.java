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
public class Admin {
    @Id
    private String adminId;
    private String adminName;
}
