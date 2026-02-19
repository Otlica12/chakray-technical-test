package com.chakray.DTO;

import lombok.Data;

@Data
public class LoginRequest {
    private String taxId;
    private String password;
}
