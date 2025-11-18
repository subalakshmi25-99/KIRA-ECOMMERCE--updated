package com.tekPyramid.BookMyDoctor.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "leave_requests")
public class LeaveRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long leaveId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", nullable = false)
    @NotNull(message = "Doctor is required")
    private Doctor doctor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "admin_id")
    private Admin admin;

    @NotNull(message = "From date cannot be null")
    @FutureOrPresent(message = "From date must be today or future date")
    private LocalDate fromDate;

    @NotNull(message = "To date cannot be null")
    @FutureOrPresent(message = "To date must be today or future date")
    private LocalDate toDate;

    @NotNull(message = "Status cannot be null")
    private String status;
}
