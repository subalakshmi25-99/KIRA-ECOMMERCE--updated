package com.tekPyramid.BookMyDoctor.mapper;

import com.tekPyramid.BookMyDoctor.dto.AppointmentDTO;
import com.tekPyramid.BookMyDoctor.entity.Appointment;

public class AppointmentMapper {

    public static AppointmentDTO toDTO(Appointment appointment) {
        if (appointment == null) return null;

        return AppointmentDTO.builder()
                .appointmentId(appointment.getAppointmentId())
                .appointmentDate(appointment.getAppointmentDate())
                .appointmentTime(appointment.getAppointmentTime())
                .reason(appointment.getReason())
                .status(appointment.getStatus())
                .createdDate(appointment.getCreatedDate())
                .doctorId(appointment.getDoctor() != null ? appointment.getDoctor().getDoctorId() : null)
                .doctorName(appointment.getDoctor() != null ? appointment.getDoctor().getName() : null)
                .userId(appointment.getUser() != null ? appointment.getUser().getUserId() : null)
                .userName(appointment.getUser() != null ? appointment.getUser().getName() : null)
                .build();
    }

    public static Appointment toEntity(AppointmentDTO dto) {
        if (dto == null) return null;

        return Appointment.builder()
                .appointmentId(dto.getAppointmentId())
                .appointmentDate(dto.getAppointmentDate())
                .appointmentTime(dto.getAppointmentTime())
                .reason(dto.getReason())
                .status(dto.getStatus())
                .createdDate(dto.getCreatedDate())
                .build();
    }
}
