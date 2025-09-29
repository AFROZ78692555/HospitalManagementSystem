package com.example.app.service.impl;

import com.example.app.controller.LoginReq;
import com.example.app.controller.SignupReq;
import com.example.app.entity.AppUser;
import com.example.app.entity.Role;
import com.example.app.repository.UserRepository;
import com.example.app.security.JwtService;
import com.example.app.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class AuthServiceImpl implements AuthService {

  private final UserRepository repo;
  private final PasswordEncoder encoder;
  private final JwtService jwt;

  public AuthServiceImpl(UserRepository repo, PasswordEncoder encoder, JwtService jwt) {
    this.repo = repo;
    this.encoder = encoder;
    this.jwt = jwt;
  }

  @Override
  public String signup(SignupReq req) {
    if (repo.existsByEmail(req.getEmail())) throw new RuntimeException("Email already registered");
    Role role = Role.valueOf(req.getRole().toUpperCase());
    AppUser u = AppUser.builder()
      .fullName(req.getFullName())
      .email(req.getEmail())
      .passwordHash(encoder.encode(req.getPassword()))
      .role(role)
      .build();
    repo.save(u);
    return jwt.generate(u.getEmail(), Map.of("role", u.getRole().name(), "name", u.getFullName()));
  }

  @Override
  public String login(LoginReq req) {
    var u = repo.findByEmail(req.getEmail()).orElseThrow(() -> new RuntimeException("Invalid credentials"));
    if (!encoder.matches(req.getPassword(), u.getPasswordHash())) throw new RuntimeException("Invalid credentials");
    return jwt.generate(u.getEmail(), Map.of("role", u.getRole().name(), "name", u.getFullName()));
  }
}
