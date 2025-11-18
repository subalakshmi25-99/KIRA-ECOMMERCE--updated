package com.tekPyramid.BookMyDoctor.service;

import com.tekPyramid.BookMyDoctor.dto.LeaveRequestDTO;
import com.tekPyramid.BookMyDoctor.entity.LeaveRequest;
import java.util.List;

public interface LeaveRequestService {
    LeaveRequestDTO createLeaveRequest(LeaveRequest leave);
    List<LeaveRequestDTO> getAllLeaveRequests();
    LeaveRequestDTO getLeaveRequestById(Long id);
    LeaveRequestDTO updateLeaveRequest(Long id, LeaveRequest leave);
    void deleteLeaveRequest(Long id);
    LeaveRequestDTO approveOrRejectLeave(Long id, String status);

}
