package com.tekPyramid.BookMyDoctor.serviceimpl;

import com.tekPyramid.BookMyDoctor.dto.AppointmentDTO;
import com.tekPyramid.BookMyDoctor.entity.Appointment;
import com.tekPyramid.BookMyDoctor.mapper.AppointmentMapper;
import com.tekPyramid.BookMyDoctor.repository.AppointmentRepository;
import com.tekPyramid.BookMyDoctor.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;

    @Override
    public AppointmentDTO createAppointment(Appointment appointment) {
        Appointment saved = appointmentRepository.save(appointment);
        return AppointmentMapper.toDTO(saved);
    }

    @Override
    public List<AppointmentDTO> getAllAppointments() {
        return appointmentRepository.findAll()
                .stream()
                .map(AppointmentMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AppointmentDTO getAppointmentById(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("❌ Appointment not found with ID: " + id));
        return AppointmentMapper.toDTO(appointment);
    }

    @Override
    public AppointmentDTO updateAppointment(Long id, Appointment appointment) {
        Appointment existing = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("❌ Appointment not found with ID: " + id));

        existing.setAppointmentDate(appointment.getAppointmentDate());
        existing.setAppointmentTime(appointment.getAppointmentTime());
        existing.setReason(appointment.getReason());
        existing.setStatus(appointment.getStatus());
        existing.setDoctor(appointment.getDoctor());
        existing.setUser(appointment.getUser());

        return AppointmentMapper.toDTO(appointmentRepository.save(existing));
    }

    @Override
    public void deleteAppointment(Long id) {
        if (!appointmentRepository.existsById(id)) {
            throw new RuntimeException("❌ Appointment not found to delete with ID: " + id);
        }
        appointmentRepository.deleteById(id);
    }

    @Override
    public List<AppointmentDTO> getAppointmentsByDoctor(Long doctorId) {
        return appointmentRepository.findByDoctor_DoctorId(doctorId)
                .stream()
                .map(AppointmentMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<AppointmentDTO> getAppointmentsByUser(Long userId) {
        return appointmentRepository.findByUser_UserId(userId)
                .stream()
                .map(AppointmentMapper::toDTO)
                .collect(Collectors.toList());
    }
}
