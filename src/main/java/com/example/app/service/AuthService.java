package com.example.app.service;

import com.example.app.controller.LoginReq;
import com.example.app.controller.SignupReq;

public interface AuthService {
  String signup(SignupReq req);
  String login(LoginReq req);
}
