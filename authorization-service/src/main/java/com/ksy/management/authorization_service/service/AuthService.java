package com.ksy.management.authorization_service.service;

import com.ksy.management.authorization_service.domain.User;
import com.ksy.management.authorization_service.dto.LoginRequest;
import com.ksy.management.authorization_service.dto.LoginResponse;
import com.ksy.management.authorization_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private JwtService jwtService;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public LoginResponse login(LoginRequest loginRequest) {
		Optional<User> userOpt = userRepository.findByUsername(loginRequest.getUsername());
		
		if (userOpt.isPresent() && userOpt.get().isActive()) {
			User user = userOpt.get();
			if (passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
				String token = jwtService.generateToken(user.getUsername(), user.getRole());
				return new LoginResponse(token, user.getUsername(), user.getRole(), "로그인 성공");
			}
		}
		
		return new LoginResponse(null, null, null, "잘못된 사용자명 또는 비밀번호입니다.");
	}

	public void initializeUsers() {
		if (userRepository.count() == 0) {
			User admin = new User();
			admin.setUsername("admin");
			admin.setPassword(passwordEncoder.encode("admin123"));
			admin.setRole("ADMIN");
			admin.setActive(true);
			userRepository.save(admin);

			User user = new User();
			user.setUsername("user");
			user.setPassword(passwordEncoder.encode("user123"));
			user.setRole("USER");
			user.setActive(true);
			userRepository.save(user);
		}
	}
}
