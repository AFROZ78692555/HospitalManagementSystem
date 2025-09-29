package com.example.app.controller;

import com.example.app.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  private final AuthService authService;

  public AuthController(AuthService authService) {
    this.authService = authService;
  }

  @PostMapping("/signup")
  public ResponseEntity<ApiResponse<AuthRes>> signup(@Valid @RequestBody SignupReq req) {
    String token = authService.signup(req);
    return ResponseEntity.ok(new ApiResponse<>(true, "Signup success", new AuthRes(token)));
  }

  @PostMapping("/login")
  public ResponseEntity<ApiResponse<AuthRes>> login(@Valid @RequestBody LoginReq req) {
    String token = authService.login(req);
    return ResponseEntity.ok(new ApiResponse<>(true, "Login success", new AuthRes(token)));
  }
}
