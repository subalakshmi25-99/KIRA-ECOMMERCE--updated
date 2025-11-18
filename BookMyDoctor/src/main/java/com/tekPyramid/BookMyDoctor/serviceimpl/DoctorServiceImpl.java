package com.tekPyramid.BookMyDoctor.serviceimpl;

import com.tekPyramid.BookMyDoctor.dto.DoctorDTO;
import com.tekPyramid.BookMyDoctor.entity.Doctor;
import com.tekPyramid.BookMyDoctor.mapper.DoctorMapper;
import com.tekPyramid.BookMyDoctor.repository.DoctorRepository;
import com.tekPyramid.BookMyDoctor.response.ApiResponse;
import com.tekPyramid.BookMyDoctor.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public ApiResponse<DoctorDTO> addDoctor(DoctorDTO doctorDTO) {
        Doctor doctor = DoctorMapper.toEntity(doctorDTO);
        doctor.setPassword(passwordEncoder.encode("default123")); // or from frontend if provided
        Doctor saved = doctorRepository.save(doctor);
        return ApiResponse.<DoctorDTO>builder()
                .message("Doctor added successfully")
                .data(DoctorMapper.toDTO(saved))
                .build();
    }

    @Override
    public ApiResponse<List<DoctorDTO>> getAllDoctors() {
        List<DoctorDTO> doctors = doctorRepository.findAll()
                .stream().map(DoctorMapper::toDTO)
                .collect(Collectors.toList());
        return ApiResponse.<List<DoctorDTO>>builder()
                .message("All doctors retrieved")
                .data(doctors)
                .build();
    }

    @Override
    public ApiResponse<DoctorDTO> getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found with ID: " + id));
        return ApiResponse.<DoctorDTO>builder()
                .message("Doctor found")
                .data(DoctorMapper.toDTO(doctor))
                .build();
    }

    @Override
    public ApiResponse<DoctorDTO> updateDoctor(Long id, DoctorDTO doctorDTO) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found with ID: " + id));

        doctor.setName(doctorDTO.getName());
        doctor.setSpecialist(doctorDTO.getSpecialist());
        doctor.setPhone(doctorDTO.getPhone());
        doctor.setRating(doctorDTO.getRating());
        doctor.setDob(doctorDTO.getDob());
        doctor.setEmail(doctorDTO.getEmail());
        doctor.setUsername(doctorDTO.getUsername());

        Doctor updated = doctorRepository.save(doctor);
        return ApiResponse.<DoctorDTO>builder()
                .message("Doctor updated successfully")
                .data(DoctorMapper.toDTO(updated))
                .build();
    }

    @Override
    public ApiResponse<String> deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
        return ApiResponse.<String>builder()
                .message("Doctor deleted successfully")
                .data("Deleted ID: " + id)
                .build();
    }
}
