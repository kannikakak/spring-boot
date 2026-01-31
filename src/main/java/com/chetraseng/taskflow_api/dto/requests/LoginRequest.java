package com.chetraseng.taskflow_api.dto.requests;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}