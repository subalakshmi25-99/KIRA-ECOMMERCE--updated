package com.tekPyramid.BookMyDoctor.repository;

import com.tekPyramid.BookMyDoctor.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByDoctor_DoctorId(Long doctorId);
    List<Appointment> findByUser_UserId(Long userId);
}
