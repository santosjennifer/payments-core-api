package com.santos.exception.dto;

import java.util.Map;

public class ApiErrorResponse {

	private final String error;
	private final Map<String, String> details;

	public ApiErrorResponse(String error, Map<String, String> details) {
		this.error = error;
		this.details = details;
	}

	public String getError() {
		return error;
	}

	public Map<String, String> getDetails() {
		return details;
	}

}
