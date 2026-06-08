package com.deliveryops.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class AuthResponse {
    private String token;
    private UserResponse user;
    private List<String> roles;
}
