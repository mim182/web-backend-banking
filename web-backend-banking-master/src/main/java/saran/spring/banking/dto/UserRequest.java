package saran.spring.banking.dto;

import lombok.Builder;

@Builder
public record UserRequest(
        String username,
        String email,
        String password,
        String role
) {
}
