package com.tekPyramid.BookMyDoctor.mapper;

import com.tekPyramid.BookMyDoctor.dto.DoctorDTO;
import com.tekPyramid.BookMyDoctor.entity.Doctor;

public class DoctorMapper {

    public static DoctorDTO toDTO(Doctor doctor) {
        return DoctorDTO.builder()
                .doctorId(doctor.getDoctorId())
                .name(doctor.getName())
                .specialist(doctor.getSpecialist())
                .phone(doctor.getPhone())
                .rating(doctor.getRating())
                .dob(doctor.getDob())
                .email(doctor.getEmail())
                .username(doctor.getUsername())
                .build();
    }

    public static Doctor toEntity(DoctorDTO dto) {
        return Doctor.builder()
                .doctorId(dto.getDoctorId())
                .name(dto.getName())
                .specialist(dto.getSpecialist())
                .phone(dto.getPhone())
                .rating(dto.getRating())
                .dob(dto.getDob())
                .email(dto.getEmail())
                .username(dto.getUsername())
                .build();
    }
}
