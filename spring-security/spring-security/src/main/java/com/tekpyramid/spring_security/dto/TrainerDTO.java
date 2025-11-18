package com.tekpyramid.spring_security.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class TrainerDTO {

    private String trainerId;
    private String trainerName;
    private String trainerTechnology;
    private String password;

}