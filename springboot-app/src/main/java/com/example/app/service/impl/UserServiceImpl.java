package com.example.app.service.impl;

import com.example.app.controller.UserRes;
import com.example.app.repository.UserRepository;
import com.example.app.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

  private final UserRepository repo;

  public UserServiceImpl(UserRepository repo) { this.repo = repo; }

  @Override
  public UserRes me(String email) {
    var u = repo.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
    return UserRes.builder().id(u.getId()).fullName(u.getFullName()).email(u.getEmail()).role(u.getRole().name()).build();
  }
}
