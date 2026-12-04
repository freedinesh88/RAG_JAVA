
package com.dinesh.user;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dinesh.security.JwtService;
import com.dinesh.user.dto.AuthResponse;
import com.dinesh.user.dto.LoginRequest;
import com.dinesh.user.dto.RegisterRequest;
import com.dinesh.user.dto.UserResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public AuthResponse register(RegisterRequest request) throws Exception {

        String email = request.email().trim().toLowerCase();

        if (userRepository.existsByEmail(email)) {
            throw new Exception("An account with this email already exists");
        }

        if (CommonPasswords.LIST.contains(request.password().toLowerCase())) {
            throw new Exception("That password is too common - choose another one");
        }

        User user = User.register(
                email,
                passwordEncoder.encode(request.password()),
                request.fullName()
        );

        user = userRepository.save(user);

        return toAuthResponse(user);
    }

    public AuthResponse login(LoginRequest request) throws Exception {

        String email = request.email().trim().toLowerCase();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new BadCredentialsException("Invalid email or password"));

        // Verify password
        if (!passwordEncoder.matches(
                request.password(),
                user.getPasswordHash())) {

            throw new BadCredentialsException("Invalid email or password");
        }

        // Check account status
        if (user.getStatus() == UserStatus.SUSPEND) {
            throw new BadCredentialsException("This account has been suspended");
        }

        return toAuthResponse(user);
    }

    private AuthResponse toAuthResponse(User user) {

        String jwt = jwtService.generateAccessToken(
                user.getId(),
                user.getEmail(),
                user.getRole().name()
        );

        return new AuthResponse(jwt, UserResponse.from(user));
    }
}