package com.dinesh.security;

import java.io.IOException;
import java.util.UUID;

import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import com.dinesh.common.ApiError;
import com.dinesh.common.ApiResponse;
import com.dinesh.common.ErrorCode;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import tools.jackson.databind.ObjectMapper;

@Component
@RequiredArgsConstructor
public class RestAccessDeniedHandler implements AccessDeniedHandler {

	private final ObjectMapper objectMapper;

	@Override
	public void handle(HttpServletRequest request, HttpServletResponse response,
			AccessDeniedException accessDeniedException) throws IOException, ServletException {
		response.setStatus(ErrorCode.FORBIDDEN.status().value());
		response.setContentType(MediaType.APPLICATION_JSON_VALUE);

		String traceId = UUID.randomUUID().toString();
		ApiError error = ApiError.of(ErrorCode.FORBIDDEN, "You dont have permission to use this");
		response.getWriter().write(objectMapper.writeValueAsString(ApiResponse.error(error, traceId)));

	}

}
