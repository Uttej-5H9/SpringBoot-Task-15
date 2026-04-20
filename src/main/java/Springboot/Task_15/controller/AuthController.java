package Springboot.Task_15.controller;

import Springboot.Task_15.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String username) {
        // Normally you'd validate username/password here
        String token = jwtUtil.generateToken(username);
        return ResponseEntity.ok(token);
    }
}
