package com.dinesh.user;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dinesh.common.ApiResponse;
import com.dinesh.user.dto.AuthResponse;
import com.dinesh.user.dto.LoginRequest;
import com.dinesh.user.dto.RegisterRequest;
import com.dinesh.user.dto.UserResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

	private final AuthService authService;
	private final UserService userService;

	@PostMapping("/register")
	public ResponseEntity<ApiResponse<AuthResponse>> register(@Valid @RequestBody RegisterRequest request)
			throws Exception {

		AuthResponse authResponse = authService.register(request);

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ApiResponse.ok(authResponse, "User registered successfully"));
	}

	@PostMapping("/login")
	public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request) throws Exception {

		AuthResponse authResponse = authService.login(request);

		return ResponseEntity.ok(ApiResponse.ok(authResponse));
	}

}
