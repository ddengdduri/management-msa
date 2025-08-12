package com.ksy.management.user_service.config.error.exception;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.ksy.management.user_service.config.error.ErrorCode;
import com.ksy.management.user_service.config.error.ErrorResponse;
import com.ksy.management.user_service.config.provider.MessageSourceProvider;
import com.ksy.management.user_service.domain.vo.ResponseErrorMessage;

import lombok.extern.slf4j.Slf4j;

@ControllerAdvice
@ResponseBody
@Slf4j
public class ErrorExceptionCtrl {
	@Autowired
	private MessageSource messageSource = null;

	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	protected ErrorResponse handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
		final List<ErrorResponse.FieldError> fieldErrors = getFieldErrors(e.getBindingResult());
		return buildFieldErrors(ErrorCode.INPUT_VALUE_INVALID, fieldErrors);
	}

	@ExceptionHandler(BindException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	protected ErrorResponse handleBindException(org.springframework.validation.BindException e) {
		final List<ErrorResponse.FieldError> fieldErrors = getFieldErrors(e.getBindingResult());
		return buildFieldErrors(ErrorCode.INPUT_VALUE_INVALID, fieldErrors);
	}

	@ExceptionHandler(CustomException.class)
	protected ResponseEntity<ResponseErrorMessage> handleCustomException(CustomException e) {
		return getResponseEntity(e.getErrorCode());
	}

	private List<ErrorResponse.FieldError> getFieldErrors(BindingResult bindingResult) {
		final List<FieldError> errors = bindingResult.getFieldErrors();
		return errors.parallelStream().map(error -> ErrorResponse.FieldError.builder()
				.reason(error.getDefaultMessage())
				.field(error.getField())
				.value((String) error.getRejectedValue())
				.build())
			.collect(Collectors.toList());
	}

	private ResponseEntity<ResponseErrorMessage> getResponseEntity(ErrorCode e) {
		return ResponseEntity
				.status(e.getHttpStatus())
				.body(ResponseErrorMessage.builder()
						.status(e.getHttpStatus().value())
						.name(e.name())
						.code(e.getCode())
						.message(getMessage(e.getMessage()))
						.build());
	}

	private ErrorResponse buildFieldErrors(ErrorCode errorCode, List<ErrorResponse.FieldError> errors) {
		return ErrorResponse.builder()
				.code(errorCode.getCode())
				.status(errorCode.getHttpStatus())
				.message(this.getMessage(errorCode.getMessage()))
				.errors(errors)
				.build();
	}


	private String getMessage(String message) {
		return MessageSourceProvider.getMessage(message, null,LocaleContextHolder.getLocale());
	}
}