
package com.dinesh.user.dto;

import java.time.Instant;
import java.util.UUID;

import com.dinesh.user.User;

public record UserResponse(UUID id, String email, String fullName, String role, boolean emailVerified,
		Instant createdAt) {

	public static UserResponse from(User user) {
		return new UserResponse(user.getId(), user.getEmail(), user.getFullName(), user.getRole().name(),
				user.isEmailVerified(), user.getCreatedAt());
	}
}
