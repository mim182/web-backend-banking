package saran.spring.banking.dto;

import saran.spring.banking.entity.User;

public record UserResponse(
        Long id,
        String username,
        String email,
        String role
) {
    public static UserResponse fromUserEntity(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole()
        );
    }
}
