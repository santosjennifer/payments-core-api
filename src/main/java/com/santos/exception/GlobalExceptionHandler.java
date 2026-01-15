package com.santos.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.santos.exception.dto.ApiErrorResponse;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex) {
		Map<String, String> errors = new HashMap<>();

		ex.getBindingResult().getFieldErrors()
				.forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

		ApiErrorResponse response = new ApiErrorResponse("VALIDATION_ERROR", errors);

		return ResponseEntity.unprocessableContent().body(response);
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ApiErrorResponse> handleJsonParseError(HttpMessageNotReadableException ex) {
		ApiErrorResponse response = new ApiErrorResponse("INVALID_REQUEST_PAYLOAD",
				Map.of("message", "Invalid value for one or more fields. Check enum values and formats."));

		return ResponseEntity.unprocessableContent().body(response);
	}

	@ExceptionHandler(BusinessException.class)
	public ResponseEntity<ApiErrorResponse> handleBusinessException(BusinessException ex) {
		ApiErrorResponse response = new ApiErrorResponse("BUSINESS_ERROR", Map.of("message", ex.getMessage()));

		return ResponseEntity.unprocessableContent().body(response);
	}

	@ExceptionHandler(MissingServletRequestParameterException.class)
	public ResponseEntity<ApiErrorResponse> handleMissingParams(MissingServletRequestParameterException ex) {

		ApiErrorResponse response = new ApiErrorResponse("MISSING_REQUIRED_PARAMETER",
				Map.of("message", String.format("Required request parameter '%s' is missing", ex.getParameterName())));

		return ResponseEntity.unprocessableContent().body(response);
	}

}
