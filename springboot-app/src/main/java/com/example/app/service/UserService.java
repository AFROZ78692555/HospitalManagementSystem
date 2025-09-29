package com.example.app.service;

import com.example.app.controller.UserRes;

public interface UserService {
  UserRes me(String email);
}
