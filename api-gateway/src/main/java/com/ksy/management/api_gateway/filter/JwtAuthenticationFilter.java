package com.ksy.management.api_gateway.filter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class JwtAuthenticationFilter implements GlobalFilter, Ordered {

	@Value("${jwt.secret}")
	private String jwtSecret;

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		ServerHttpRequest request = exchange.getRequest();
		String path = request.getPath().value();

		// 인증이 필요하지 않은 경로들
		if (isPublicPath(path)) {
			return chain.filter(exchange);
		}

		// Authorization 헤더에서 JWT 토큰 추출
		String token = getTokenFromRequest(request);
		if (!StringUtils.hasText(token)) {
			exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
			return exchange.getResponse().setComplete();
		}

		// JWT 토큰 검증
		try {
			Claims claims = validateToken(token);
			// 검증된 토큰의 정보를 헤더에 추가
			ServerHttpRequest modifiedRequest = request.mutate()
					.header("X-User-Id", claims.getSubject())
					.header("X-User-Role", claims.get("role", String.class))
					.build();
			return chain.filter(exchange.mutate().request(modifiedRequest).build());
		} catch (Exception e) {
			exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
			return exchange.getResponse().setComplete();
		}
	}

	private boolean isPublicPath(String path) {
		return path.startsWith("/auth/login") ||
				path.startsWith("/actuator") ||
				path.startsWith("/fallback");
	}

	private String getTokenFromRequest(ServerHttpRequest request) {
		String bearerToken = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
		if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
			return bearerToken.substring(7);
		}
		return null;
	}

	private Claims validateToken(String token) {
		return Jwts.parser()
				.verifyWith(io.jsonwebtoken.security.Keys.hmacShaKeyFor(jwtSecret.getBytes()))
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}

	@Override
	public int getOrder() {
		return -100; // 높은 우선순위
	}
}
