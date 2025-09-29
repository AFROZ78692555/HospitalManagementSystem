package com.example.app.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users", uniqueConstraints = @UniqueConstraint(columnNames = "email"))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AppUser {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(nullable=false) private String fullName;
  @Column(nullable=false, unique=true, length=120) private String email;
  @Column(nullable=false, length=255) private String passwordHash;
  @Enumerated(EnumType.STRING) @Column(nullable=false, length=20) private Role role;
}
