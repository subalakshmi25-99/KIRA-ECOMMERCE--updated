package com.tekpyramid.spring_security.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RequestMapping(path = "api")
@RestController
public class SpecificApiController {

    @GetMapping(path = "employee")
    public String onlyForEmployee() {
        return "This was only for employee";
    }

    @GetMapping(path = "employee-admin")
    public String onlyForEmployeeAndAdmin() {
        return "This was only for employee and admin";
    }

    @GetMapping(path = "student")
    public String onlyForStudent() {
        return "This was only for student";
    }

    @GetMapping(path = "student-admin")
    public String onlyForStudentAndAdmin() {
        return "This was only for  student and admin";
    }

    @GetMapping(path = "trainer")
    public String onlyForTrainer() {
        return "This was only for trainer";
    }

    @GetMapping(path = "trainer-admin")
    public String onlyForTrainerAndAdmin() {
        return "This was only for trainer and admin";
    }

}

