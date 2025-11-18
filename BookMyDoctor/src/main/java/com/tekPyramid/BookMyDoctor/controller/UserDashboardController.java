package com.tekPyramid.BookMyDoctor.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserDashboardController {

    @GetMapping("/dashboard")
    public String dashboard() {
        return "🙋‍♀️ Welcome User! You can book and view your appointments.";
    }
}
