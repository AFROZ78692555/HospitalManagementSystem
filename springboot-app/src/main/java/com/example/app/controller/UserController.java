package com.example.app.controller;

import com.example.app.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  @GetMapping("/me")
  public ResponseEntity<ApiResponse<UserRes>> me(Authentication auth) {
    if (auth == null) return ResponseEntity.status(401).build();
    var data = userService.me(auth.getName());
    return ResponseEntity.ok(new ApiResponse<>(true, "Profile", data));
  }
}
