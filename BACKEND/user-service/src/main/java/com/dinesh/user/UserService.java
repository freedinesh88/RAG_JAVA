package com.dinesh.user;

import java.util.UUID;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserRepository userRepository;

	public User getById(UUID id) throws Exception {
		return userRepository.findById(id).orElseThrow(() -> new Exception("User not found with id: " + id));
	}

}
