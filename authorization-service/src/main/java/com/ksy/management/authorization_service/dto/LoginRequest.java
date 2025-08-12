package com.ksy.management.authorization_service.dto;

import lombok.Data;

@Data
public class LoginRequest {
	private String username;
	private String password;
}
