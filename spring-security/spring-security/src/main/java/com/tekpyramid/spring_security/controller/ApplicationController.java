package com.tekpyramid.spring_security.controller;




import com.tekpyramid.spring_security.dto.EmployeeDTO;
import com.tekpyramid.spring_security.dto.LoginDTO;
import com.tekpyramid.spring_security.dto.StudentDTO;
import com.tekpyramid.spring_security.dto.TrainerDTO;
import com.tekpyramid.spring_security.jwt_utils.JwtUtils;
import com.tekpyramid.spring_security.response.ApiResponse;
import com.tekpyramid.spring_security.service.EmployeeService;
import com.tekpyramid.spring_security.service.StudentService;
import com.tekpyramid.spring_security.service.TrainerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/public")
@RequiredArgsConstructor
@Slf4j
public class ApplicationController {

    private final TrainerService trainerService;
    private final EmployeeService employeeService;
    private final StudentService studentService;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;


    @PostMapping(path = "/trainer/register")
    public ApiResponse<String> registerTrainer(@RequestBody TrainerDTO trainerDto) {
        log.info("Application controller:registerTrainer execution start, {}", trainerDto);
        String trainerId = trainerService.registerTrainer(trainerDto);

        return ApiResponse.<String>builder()
                .data(trainerId)
                .message("Trainer data registered successfully")
                .timestamp(LocalDateTime.now())
                .build();
    }

    @PostMapping(path = "/student/register")
    public ApiResponse<String> registerTrainer(@RequestBody StudentDTO studentDto) {
        log.info("Application controller:registerTrainer execution start, {}", studentDto);
        String studentId = studentService.registerStudent(studentDto);

        return ApiResponse.<String>builder()
                .data(studentId)
                .message("Student registered successfully")
                .timestamp(LocalDateTime.now())
                .build();
    }

    @PostMapping(path = "/employee/register")
    public ApiResponse<String> registerEmployee(@RequestBody EmployeeDTO employeeDTO) {
        log.info("Application controller:registerTrainer execution start, {}", employeeDTO);
        String studentId = employeeService.registerEmployee(employeeDTO);

        return ApiResponse.<String>builder()
                .data(studentId)
                .message("Employee registered successfully")
                .timestamp(LocalDateTime.now())
                .build();
    }

    @PostMapping(path = "/login")
    public ApiResponse<String> registerEmployee(@RequestBody LoginDTO loginDTO) {
        log.info("Application controller:registerTrainer execution start, {}", loginDTO);

        //check user & password

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDTO.getUsername(), loginDTO.getPassword())
        );

        return ApiResponse.<String>builder()
                .message("Employee login successfully")
                .timestamp(LocalDateTime.now())
                .token(jwtUtils.generateToken(loginDTO.getUsername()))
                .build();
    }



}

