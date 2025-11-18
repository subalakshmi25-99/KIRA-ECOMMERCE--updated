package com.tekpyramid.spring_security.service;

import com.google.common.collect.Lists;

import com.tekpyramid.spring_security.dto.StudentDTO;
import com.tekpyramid.spring_security.entity.AppUser;
import com.tekpyramid.spring_security.entity.Role;
import com.tekpyramid.spring_security.entity.Student;
import com.tekpyramid.spring_security.repository.RoleRepository;
import com.tekpyramid.spring_security.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public String registerStudent(StudentDTO studentDto) {
        log.info("service logic for registering student started");

        Student student = Student.builder()
                .studentId(studentDto.getStudentId())
                .studentName(studentDto.getStudentName())
                .studentCourse(studentDto.getStudentCourse())
                .build();

        AppUser appUser = AppUser.builder()
                .username(studentDto.getStudentId())
                .password(passwordEncoder.encode(studentDto.getPassword()))
                .roles(Lists.newArrayList())
                .build();

        Role roleStudent = roleRepository.findByRoleName("ROLE_STUDENT").orElseThrow(()->new RuntimeException("Data not found in the database"));

        roleStudent.getAppUsers().add(appUser);
        appUser.getRoles().add(roleStudent);

        return studentRepository.save(student).getStudentId();
    }

}

