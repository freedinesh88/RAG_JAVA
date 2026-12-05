package com.dinesh.user;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dinesh.common.ApiResponse;
import com.dinesh.security.CurrentUser;
import com.dinesh.user.dto.UserResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
	private final UserService userService;
	@GetMapping("/me")
	public ResponseEntity<ApiResponse<UserResponse>> getUserProfile(@CurrentUser UUID userId) throws Exception {

		User user = userService.getById(userId);
		UserResponse userResponse = UserResponse.from(user);

		return ResponseEntity.ok(ApiResponse.ok(userResponse));
	}
}
