package com.dinesh.user;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dinesh.user.dto.AuthResponse;
import com.dinesh.user.dto.RegisterRequest;
import com.dinesh.user.dto.UserResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

	private final UserRepository userRepository;

	@Transactional
	public AuthResponse register(RegisterRequest request) throws Exception {

		String email = request.email().trim().toLowerCase();
		if (userRepository.existsByEmail(email)) {
			throw new Exception("an account with this email already exists");
		}
		if (CommonPasswords.LIST.contains(request.password().toLowerCase())) {
			throw new Exception("That password is too common - choose another one");
		}
		User user = User.register(email, request.password(), request.fullName());
		user = userRepository.save(user);
		return toAuthResponse(user);
	}

	private AuthResponse toAuthResponse(User user) {
		return new AuthResponse("dummy access token", UserResponse.from(user));
	}

}
