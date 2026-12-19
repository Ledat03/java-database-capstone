package com.project.back_end.controllers;
import com.project.back_end.models.*;
import com.project.back_end.repo.*;
import com.project.back_end.DTO.*;
import com.project.back_end.services.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.time.*;
import java.util.*;
@RestController
@RequestMapping("${api.path}admin")
public class AdminController {
    @Autowired private Service service;
    @Autowired private TokenService tokenService;
    private ResponseEntity<?> message(int code,String text) { return ResponseEntity.status(code).body(Map.of("message",text)); }
    private boolean valid(String token,String role) { return tokenService.validateToken(token,role); }
    @PostMapping
    public ResponseEntity<?> adminLogin(@RequestBody Admin admin) { return service.validateAdmin(admin); }
}
