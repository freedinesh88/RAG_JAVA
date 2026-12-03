package com.dinesh.security;

import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import com.dinesh.common.ApiError;
import com.dinesh.common.ApiResponse;
import com.dinesh.common.ErrorCode;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import tools.jackson.databind.ObjectMapper;

@Component
@RequiredArgsConstructor
public class RestAuthEntryPoint implements AuthenticationEntryPoint {

	private final ObjectMapper objectMapper;

	@Override
	public void commence(HttpServletRequest request, HttpServletResponse response,
			AuthenticationException authException) throws IOException {
		response.setStatus(ErrorCode.UNAUTHORIZED.status().value());
		response.setContentType(MediaType.APPLICATION_JSON_VALUE);

		String traceId = UUID.randomUUID().toString();
		ApiError error = ApiError.of(ErrorCode.UNAUTHORIZED, "Authentication is required");
		response.getWriter().write(objectMapper.writeValueAsString(ApiResponse.error(error, traceId)));
	}

}
