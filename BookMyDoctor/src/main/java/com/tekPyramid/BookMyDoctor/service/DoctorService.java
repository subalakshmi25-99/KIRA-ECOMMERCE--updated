package com.tekPyramid.BookMyDoctor.service;

import com.tekPyramid.BookMyDoctor.dto.DoctorDTO;
import com.tekPyramid.BookMyDoctor.response.ApiResponse;

import java.util.List;

public interface DoctorService {
    ApiResponse<DoctorDTO> addDoctor(DoctorDTO doctorDTO);
    ApiResponse<List<DoctorDTO>> getAllDoctors();
    ApiResponse<DoctorDTO> getDoctorById(Long id);
    ApiResponse<DoctorDTO> updateDoctor(Long id, DoctorDTO doctorDTO);
    ApiResponse<String> deleteDoctor(Long id);
}
