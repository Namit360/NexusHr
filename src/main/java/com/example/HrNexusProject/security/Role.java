package com.example.HrNexusProject.security;

import java.util.Arrays;
import java.util.Locale;
import java.util.Optional;

public enum Role {
	
	ADMIN,
	HR,
	MANAGER,
	EMPLOYEE;

	public String asAuthority() {
		return "ROLE_" + name();
	}

	public static Optional<Role> from(String value) {
		if (value == null || value.trim().isEmpty()) {
			return Optional.empty();
		}
		String normalized = value.trim().toUpperCase(Locale.ROOT);
		if (normalized.startsWith("ROLE_")) {
			normalized = normalized.substring(5);
		}
		final String roleName = normalized;
		return Arrays.stream(values())
				.filter(role -> role.name().equals(roleName))
				.findFirst();
	}

	public static Role require(String value) {
		return from(value).orElseThrow(() ->
				new IllegalArgumentException(
						"Invalid role '" + value + "'. Allowed: " + Arrays.toString(values())));
	}
}
