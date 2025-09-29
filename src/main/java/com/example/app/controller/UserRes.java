package com.example.app.controller;

import lombok.Builder;
import lombok.Data;

@Data @Builder
public class UserRes {
  private Long id;
  private String fullName;
  private String email;
  private String role;
}
