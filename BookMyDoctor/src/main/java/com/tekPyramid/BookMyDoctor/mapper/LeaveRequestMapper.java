package com.tekPyramid.BookMyDoctor.mapper;

import com.tekPyramid.BookMyDoctor.dto.LeaveRequestDTO;
import com.tekPyramid.BookMyDoctor.entity.LeaveRequest;

public class LeaveRequestMapper {

    public static LeaveRequestDTO toDTO(LeaveRequest leave) {
        if (leave == null) return null;

        return LeaveRequestDTO.builder()
                .leaveId(leave.getLeaveId())
                .doctorId(leave.getDoctor() != null ? leave.getDoctor().getDoctorId() : null)
                .doctorName(leave.getDoctor() != null ? leave.getDoctor().getName() : null)
                .adminId(leave.getAdmin() != null ? leave.getAdmin().getAdminId() : null)
                .adminName(leave.getAdmin() != null ? leave.getAdmin().getUsername() : null)
                .fromDate(leave.getFromDate())
                .toDate(leave.getToDate())
                .status(leave.getStatus())
                .build();
    }

    public static LeaveRequest toEntity(LeaveRequestDTO dto) {
        if (dto == null) return null;

        return LeaveRequest.builder()
                .fromDate(dto.getFromDate())
                .toDate(dto.getToDate())
                .status(dto.getStatus())
                .build();
    }
}
