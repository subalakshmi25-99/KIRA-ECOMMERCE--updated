package com.tekPyramid.BookMyDoctor.service;

import com.tekPyramid.BookMyDoctor.dto.AppointmentDTO;
import com.tekPyramid.BookMyDoctor.entity.Appointment;
import java.util.List;

public interface AppointmentService {
    AppointmentDTO createAppointment(Appointment appointment);
    List<AppointmentDTO> getAllAppointments();
    AppointmentDTO getAppointmentById(Long id);
    AppointmentDTO updateAppointment(Long id, Appointment appointment);
    void deleteAppointment(Long id);
    List<AppointmentDTO> getAppointmentsByDoctor(Long doctorId);
    List<AppointmentDTO> getAppointmentsByUser(Long userId);
}
