package com.ksy.management.authorization_service.controller;

import com.ksy.management.authorization_service.dto.LoginRequest;
import com.ksy.management.authorization_service.dto.LoginResponse;
import com.ksy.management.authorization_service.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

	@Autowired
	private AuthService authService;

	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
		LoginResponse response = authService.login(loginRequest);
		
		if (response.getToken() != null) {
			return ResponseEntity.ok(response);
		} else {
			return ResponseEntity.badRequest().body(response);
		}
	}

	@GetMapping("/health")
	public ResponseEntity<String> health() {
		return ResponseEntity.ok("Authorization Service is running");
	}
}
