package com.tekPyramid.BookMyDoctor.controller;

import com.tekPyramid.BookMyDoctor.dto.LeaveRequestDTO;
import com.tekPyramid.BookMyDoctor.entity.LeaveRequest;
import com.tekPyramid.BookMyDoctor.response.ApiResponse;
import com.tekPyramid.BookMyDoctor.service.LeaveRequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
@RequiredArgsConstructor
public class LeaveRequestController {

    private final LeaveRequestService leaveRequestService;

    @PostMapping
    public ResponseEntity<ApiResponse<LeaveRequestDTO>> create(@Valid @RequestBody LeaveRequest leave) {
        return ResponseEntity.ok(
                ApiResponse.<LeaveRequestDTO>builder()
                        .message("✅ Leave request created successfully")
                        .data(leaveRequestService.createLeaveRequest(leave))
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<LeaveRequestDTO>>> getAll() {
        return ResponseEntity.ok(
                ApiResponse.<List<LeaveRequestDTO>>builder()
                        .message("✅ All leave requests fetched successfully")
                        .data(leaveRequestService.getAllLeaveRequests())
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LeaveRequestDTO>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.<LeaveRequestDTO>builder()
                        .message("✅ Leave request fetched successfully")
                        .data(leaveRequestService.getLeaveRequestById(id))
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<LeaveRequestDTO>> update(@PathVariable Long id, @RequestBody LeaveRequest leave) {
        return ResponseEntity.ok(
                ApiResponse.<LeaveRequestDTO>builder()
                        .message("✅ Leave request updated successfully")
                        .data(leaveRequestService.updateLeaveRequest(id, leave))
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        leaveRequestService.deleteLeaveRequest(id);
        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .message("🗑️ Leave request deleted successfully")
                        .data("Deleted ID: " + id)
                        .build()
        );
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<ApiResponse<LeaveRequestDTO>> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return ResponseEntity.ok(
                ApiResponse.<LeaveRequestDTO>builder()
                        .message("✅ Leave request " + status.toUpperCase() + " successfully")
                        .data(leaveRequestService.approveOrRejectLeave(id, status))
                        .build()
        );
    }

}
