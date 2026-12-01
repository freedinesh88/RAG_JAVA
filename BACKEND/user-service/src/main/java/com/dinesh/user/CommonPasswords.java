package com.dinesh.user;

import java.util.Set;

final class CommonPasswords {

	static final Set<String> LIST = Set.of(
			// Common passwords
			"password", "password1", "password123", "password1234", "admin", "admin123", "administrator", "welcome",
			"welcome123", "qwerty", "qwerty123", "letmein", "monkey", "dragon", "master", "login", "iloveyou",
			"sunshine", "princess", "football", "baseball", "trustno1",

			// Numeric sequences
			"123456", "1234567", "12345678", "123456789", "1234567890", "12345678910", "111111", "11111111", "000000",
			"00000000", "123123", "123123123", "654321", "987654321",

			// Keyboard patterns
			"qwertyuiop", "asdfghjkl", "zxcvbnm", "1q2w3e4r", "1q2w3e4r5t", "qazwsx", "qazwsxedc",

			// Common variations
			"abc123", "abc123456", "pass123", "passw0rd", "Password1", "Password123", "Admin@123", "Welcome@123",
			"User@123", "Test@123", "changeme", "default", "secret", "secret123", "access", "access123");

	private CommonPasswords() {
		// Prevent instantiation
	}
}