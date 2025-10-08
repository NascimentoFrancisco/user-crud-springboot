package com.study.user.modules.dto.request;

public record AuthRequestDTO(
        String email,
        String password
) {
}
