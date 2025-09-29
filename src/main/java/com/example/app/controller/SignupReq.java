package com.example.app.controller;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SignupReq {
  @NotBlank private String fullName;
  @Email private String email;
  @Size(min=6) private String password;
  @NotBlank private String role;
}
