package com.study.user.modules.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserEntityToUpdateRequestDto(
    @NotBlank(message = "This field is required.")
    String name,
    @NotBlank(message = "This filed is required.")
    @Email(message = "Please enter a valid email address.")
    String email
) {
}
