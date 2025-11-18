package com.tekPyramid.BookMyDoctor.dto;

import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentDTO {
    private Long appointmentId;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private String reason;
    private String status;
    private LocalDate createdDate;

    private Long doctorId;
    private String doctorName;

    private Long userId;
    private String userName;
}
