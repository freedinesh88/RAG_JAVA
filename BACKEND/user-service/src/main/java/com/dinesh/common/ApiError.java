package com.dinesh.common;

public record ApiError(String code, String message, String field, java.util.Map<String, Object> details) {
	public static ApiError of(ErrorCode code, String message) {
		return new ApiError(code.name(), message, null, null);
	}

	public static ApiError of(ErrorCode code, String message, java.util.Map<String, Object> details) {
		return new ApiError(code.name(), message, null, details);
	}

}
