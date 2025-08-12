package com.ksy.management.domain.error;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;

import lombok.Builder;
import lombok.Getter;

@Getter
public class ErrorResponse {

    private HttpStatus status;
    private String message;
    private String code;
    private List<FieldError> errors = new ArrayList<>();

    @Builder
    public ErrorResponse(HttpStatus status, String code, String message, List<FieldError> errors) {
        this.status = status;
        this.code = code;
        this.message = message;
        this.errors = initErrors(errors);
    }

    private List<FieldError> initErrors(List<FieldError> errors) {
        return (errors == null) ? new ArrayList<>() : errors;
    }

    @Getter
    public static class FieldError {
        private String field;
        private String value;
        private String reason;

        @Builder
        public FieldError(String field, String value, String reason) {
            this.field = field;
            this.value = value;
            this.reason = reason;
        }
    }
} 