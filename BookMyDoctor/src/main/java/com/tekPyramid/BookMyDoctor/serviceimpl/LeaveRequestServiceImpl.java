package com.tekPyramid.BookMyDoctor.service.impl;

import com.tekPyramid.BookMyDoctor.dto.LeaveRequestDTO;
import com.tekPyramid.BookMyDoctor.entity.LeaveRequest;
import com.tekPyramid.BookMyDoctor.exception.ResourceNotFoundException;
import com.tekPyramid.BookMyDoctor.mapper.LeaveRequestMapper;
import com.tekPyramid.BookMyDoctor.repository.LeaveRequestRepository;
import com.tekPyramid.BookMyDoctor.service.LeaveRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LeaveRequestServiceImpl implements LeaveRequestService {

    private final LeaveRequestRepository leaveRequestRepository;

    @Override
    public LeaveRequestDTO createLeaveRequest(LeaveRequest leave) {
        return LeaveRequestMapper.toDTO(leaveRequestRepository.save(leave));
    }

    @Override
    public List<LeaveRequestDTO> getAllLeaveRequests() {
        return leaveRequestRepository.findAll()
                .stream()
                .map(LeaveRequestMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public LeaveRequestDTO getLeaveRequestById(Long id) {
        LeaveRequest leave = leaveRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("LeaveRequest not found with id " + id));
        return LeaveRequestMapper.toDTO(leave);
    }

    @Override
    public LeaveRequestDTO updateLeaveRequest(Long id, LeaveRequest leave) {
        LeaveRequest existing = leaveRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("LeaveRequest not found with id " + id));

        existing.setFromDate(leave.getFromDate());
        existing.setToDate(leave.getToDate());
        existing.setStatus(leave.getStatus());
        existing.setDoctor(leave.getDoctor());
        existing.setAdmin(leave.getAdmin());

        return LeaveRequestMapper.toDTO(leaveRequestRepository.save(existing));
    }

    @Override
    public void deleteLeaveRequest(Long id) {
        LeaveRequest leave = leaveRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("LeaveRequest not found with id " + id));
        leaveRequestRepository.delete(leave);
    }

    @Override
    public LeaveRequestDTO approveOrRejectLeave(Long id, String status) {
        LeaveRequest leave = leaveRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("LeaveRequest not found with id " + id));

        if (!status.equalsIgnoreCase("APPROVED") && !status.equalsIgnoreCase("REJECTED")) {
            throw new IllegalArgumentException("❌ Invalid status. Use APPROVED or REJECTED.");
        }

        leave.setStatus(status.toUpperCase());
        LeaveRequest updated = leaveRequestRepository.save(leave);

        return LeaveRequestMapper.toDTO(updated);
    }

}
