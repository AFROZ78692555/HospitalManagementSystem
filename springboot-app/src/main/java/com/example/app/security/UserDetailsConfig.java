package com.example.app.security;

import com.example.app.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;

@Configuration
public class UserDetailsConfig {
  @Bean
  public UserDetailsService userDetailsService(UserRepository repo) {
    return username -> repo.findByEmail(username)
      .map(u -> User.withUsername(u.getEmail())
        .password(u.getPasswordHash())
        .authorities(u.getRole().name())
        .build())
      .orElseThrow(() -> new RuntimeException("User not found"));
  }
}
