package com.demo.project.demo.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}
