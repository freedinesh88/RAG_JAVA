package com.dinesh.common;

import org.springframework.http.HttpStatus;

public enum ErrorCode {

	VALIDATION_FAILED(HttpStatus.UNPROCESSABLE_CONTENT), NOT_FOUND(HttpStatus.NOT_FOUND),
	UNAUTHORIZED(HttpStatus.UNAUTHORIZED), FORBIDDEN(HttpStatus.FORBIDDEN), RATE_LIMITED(HttpStatus.TOO_MANY_REQUESTS),
	FILE_TOO_LARGE(HttpStatus.PAYLOAD_TOO_LARGE);

	private final HttpStatus status;

	ErrorCode(HttpStatus httpStatus) {
		this.status = httpStatus;
	}

	public HttpStatus status() {
		return status;
	}

}
