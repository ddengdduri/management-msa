package com.ksy.management.domain.error;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    INPUT_VALUE_INVALID(HttpStatus.BAD_REQUEST, "ALL-M00", "msg.input.invalid"),
    NOT_FOUND_USER(HttpStatus.NOT_FOUND, "NOT-FOUND-U", "msg.notFound.user"),
    NOT_FOUND_DEPARTMENT(HttpStatus.NOT_FOUND, "NOT-FOUND-D", "msg.notFound.department"),
    NOT_FOUND_EMPLOYEE(HttpStatus.NOT_FOUND, "NOT-FOUND-E", "msg.notFound.employee"),
    DUPLICATE_EMPLOYEE(HttpStatus.CONFLICT, "DUPLI", "이미 해당 사용자로 사원이 등록되어 있습니다."),
    
    // 500: INTERNAL SERVER ERROR
    ERROR_DATABASE_OPERATION(HttpStatus.INTERNAL_SERVER_ERROR, "", "msg.errorOccurred.inDbOperation");

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;
} 