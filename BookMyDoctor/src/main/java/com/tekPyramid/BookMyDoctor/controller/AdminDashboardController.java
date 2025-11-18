package com.tekPyramid.BookMyDoctor.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminDashboardController {

    @GetMapping("/dashboard")
    public String dashboard() {
        return "👑 Welcome Admin! You have full access.";
    }
}
