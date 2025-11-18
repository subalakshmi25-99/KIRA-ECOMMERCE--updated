package com.tekpyramid.spring_security.service;

import com.google.common.collect.Lists;

import com.tekpyramid.spring_security.dto.EmployeeDTO;
import com.tekpyramid.spring_security.entity.AppUser;
import com.tekpyramid.spring_security.entity.Employee;
import com.tekpyramid.spring_security.entity.Role;
import com.tekpyramid.spring_security.repository.EmployeeRepository;
import com.tekpyramid.spring_security.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {


    private final RoleRepository roleRepository;
    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public String registerEmployee(EmployeeDTO employeeDTO) {

        log.info("service logic for registering employee started");

        Employee employee = Employee.builder()
                .employeeId(employeeDTO.getEmployeeId())
                .employeeName(employeeDTO.getEmployeeName())
                .employeeDesignation(employeeDTO.getEmployeeDesignation())
                .build();

        AppUser appUser = AppUser.builder()
                .username(employeeDTO.getEmployeeId())
                .password(passwordEncoder.encode(employeeDTO.getPassword()))
                .roles(Lists.newArrayList())
                .build();

        Role roleEmployee = roleRepository.findByRoleName("ROLE_EMPLOYEE").orElseThrow(()->new RuntimeException("Data not found in the database"));

        roleEmployee.getAppUsers().add(appUser);
        appUser.getRoles().add(roleEmployee);

        return employeeRepository.save(employee).getEmployeeId();
    }



}

