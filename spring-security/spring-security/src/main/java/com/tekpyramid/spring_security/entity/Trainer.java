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
public class Trainer {
    @Id
    private String trainerId;
    private String trainerName;
    private String trainerTechnology;
}