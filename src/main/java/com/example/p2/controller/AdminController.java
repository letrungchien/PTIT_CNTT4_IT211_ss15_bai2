package com.example.p2.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AdminController {
    @PostMapping("/auth/register")
    public ResponseEntity<String> register() {
        return ResponseEntity.status(HttpStatus.CREATED).body("REST API: Dang ky tai khoan thanh cong (Public)!");
    }

    @PostMapping("/auth/login")
    public ResponseEntity<String> login() {
        return ResponseEntity.ok("REST API: Dang nhap thanh cong. Cookie XSRF-TOKEN da duoc khoi tao (Public)!");
    }

    @GetMapping("/customer/services")
    public ResponseEntity<String> getCustomerServices() {
        return ResponseEntity.ok("REST API: Lay danh sach dich vu khach hang thanh cong (Authenticated OK)!");
    }

    @PostMapping("/customer/support")
    public ResponseEntity<String> createSupportTicket() {
        return ResponseEntity.status(HttpStatus.CREATED).body("REST API: Gui yeu cau ho tro thanh cong (CSRF & Authenticated Match)!");
    }
}
