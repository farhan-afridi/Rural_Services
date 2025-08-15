package com.gigfinder.dto;

import lombok.Data;

@Data
public class RegisterDTO {
    private String name;
    private String email;
    private String phone;
    private String password;
    private String role; // "WORKER" or "CLIENT"
}
