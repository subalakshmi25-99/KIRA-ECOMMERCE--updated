package com.tekPyramid.BookMyDoctor.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeaveRequestDTO {
    private Long leaveId;
    private Long doctorId;
    private String doctorName;
    private Long adminId;
    private String adminName;
    private LocalDate fromDate;
    private LocalDate toDate;
    private String status;
}
