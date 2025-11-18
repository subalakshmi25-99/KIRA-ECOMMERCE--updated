package com.tekPyramid.BookMyDoctor.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/doctor")
public class DoctorDashboardController {

    @GetMapping("/dashboard")
    public String dashboard() {
        return "🩺 Welcome Doctor! You can view and manage your appointments.";
    }
}
