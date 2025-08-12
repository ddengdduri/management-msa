package com.ksy.management.api_gateway.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@RestController
public class FallbackController {

	@GetMapping("/fallback/user")
	public Mono<ResponseEntity<Map<String, Object>>> userServiceFallback() {
		Map<String, Object> response = new HashMap<>();
		response.put("message", "사용자 서비스가 일시적으로 사용할 수 없습니다. 잠시 후 다시 시도해주세요.");
		response.put("status", "SERVICE_UNAVAILABLE");
		response.put("timestamp", System.currentTimeMillis());

		return Mono.just(ResponseEntity.status(503).body(response));
	}

	@GetMapping("/fallback/hr")
	public Mono<ResponseEntity<Map<String, Object>>> hrServiceFallback() {
		Map<String, Object> response = new HashMap<>();
		response.put("message", "인사 서비스가 일시적으로 사용할 수 없습니다. 잠시 후 다시 시도해주세요.");
		response.put("status", "SERVICE_UNAVAILABLE");
		response.put("timestamp", System.currentTimeMillis());

		return Mono.just(ResponseEntity.status(503).body(response));
	}
}
