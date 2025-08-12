package com.ksy.management.user_service.domain.vo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ResponseErrorMessage {
	private int status;
	private String name;
	private String code;
	private String message;
}
