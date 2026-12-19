package com.project.back_end.mvc;
import com.project.back_end.services.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
@Controller
public class DashboardController {
    @Autowired private TokenService tokenService;
    @GetMapping("/adminDashboard/{token}")
    public String adminDashboard(@PathVariable String token) {
        return tokenService.validateToken(token,"admin")?"admin/adminDashboard":"redirect:/";
    }
    @GetMapping("/doctorDashboard/{token}")
    public String doctorDashboard(@PathVariable String token) {
        return tokenService.validateToken(token,"doctor")?"doctor/doctorDashboard":"redirect:/";
    }
}
