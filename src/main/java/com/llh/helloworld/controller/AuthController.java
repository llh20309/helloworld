package com.llh.helloworld.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class AuthController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello World";
    }

    @GetMapping("/login")
    public ResponseEntity<Map<String, String>> loginPage() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Please use POST method to login with username and password");
        response.put("example", "POST /login with username=test&password=123456");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(
            @RequestParam String username,
            @RequestParam String password) {
        Map<String, String> response = new HashMap<>();

        // 简单的认证逻辑（实际项目中应该使用 Spring Security 的认证机制）
        if ("test".equals(username) && "123456".equals(password)) {
            response.put("status", "success");
            response.put("message", "Login successful");
            return ResponseEntity.ok(response);
        } else {
            response.put("status", "error");
            response.put("message", "Invalid username or password");
            return ResponseEntity.status(401).body(response);
        }
    }
}