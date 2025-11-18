package com.tekPyramid.BookMyDoctor.controller;

import com.tekPyramid.BookMyDoctor.dto.AppointmentDTO;
import com.tekPyramid.BookMyDoctor.entity.Appointment;
import com.tekPyramid.BookMyDoctor.response.ApiResponse;
import com.tekPyramid.BookMyDoctor.service.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<ApiResponse<AppointmentDTO>> create(@Valid @RequestBody Appointment appointment) {
        return ResponseEntity.ok(
                ApiResponse.<AppointmentDTO>builder()
                        .message("✅ Appointment created successfully")
                        .data(appointmentService.createAppointment(appointment))
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AppointmentDTO>>> getAll() {
        return ResponseEntity.ok(
                ApiResponse.<List<AppointmentDTO>>builder()
                        .message("✅ All appointments fetched successfully")
                        .data(appointmentService.getAllAppointments())
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AppointmentDTO>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.<AppointmentDTO>builder()
                        .message("✅ Appointment fetched successfully")
                        .data(appointmentService.getAppointmentById(id))
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<AppointmentDTO>> update(@PathVariable Long id, @RequestBody Appointment appointment) {
        return ResponseEntity.ok(
                ApiResponse.<AppointmentDTO>builder()
                        .message("✅ Appointment updated successfully")
                        .data(appointmentService.updateAppointment(id, appointment))
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .message("🗑️ Appointment deleted successfully")
                        .data("Deleted ID: " + id)
                        .build()
        );
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<ApiResponse<List<AppointmentDTO>>> getByDoctor(@PathVariable Long doctorId) {
        return ResponseEntity.ok(
                ApiResponse.<List<AppointmentDTO>>builder()
                        .message("✅ Appointments fetched for doctor ID: " + doctorId)
                        .data(appointmentService.getAppointmentsByDoctor(doctorId))
                        .build()
        );
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<AppointmentDTO>>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(
                ApiResponse.<List<AppointmentDTO>>builder()
                        .message("✅ Appointments fetched for user ID: " + userId)
                        .data(appointmentService.getAppointmentsByUser(userId))
                        .build()
        );
    }
}
