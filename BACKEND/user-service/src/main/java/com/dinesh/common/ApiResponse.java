
package com.dinesh.common;

import java.time.Instant;

public record ApiResponse<T>(boolean success, T data, ApiError error, String traceId, Instant timeStamp) {

	public static <T> ApiResponse<T> ok(T data) {
		return new ApiResponse<>(true, data, null, null, Instant.now());
	}

	public static <T> ApiResponse<T> ok(T data, String traceId) {
		return new ApiResponse<>(true, data, null, traceId, Instant.now());
	}

	public static ApiResponse<Void> error(ApiError error, String traceId) {
		return new ApiResponse<>(false, null, error, traceId, Instant.now());
	}
}
