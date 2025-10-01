package com.study.user.modules.dto.request;

import com.study.user.modules.models.UserEntity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record UserEntityRequestDto(
    @NotBlank(message = "This field is required.")
    String name,
    @NotBlank(message = "This filed is required.")
    @Email(message = "Please enter a valid email address.")
    String email,
    @NotBlank(message = "This filed is required.")
    String password,
    List<String> roles
){
    public UserEntity toEntity(){
        UserEntity userEntity = new UserEntity();
        userEntity.setName(this.name);
        userEntity.setEmail(this.email);
        userEntity.setPassword(this.password);
        userEntity.setRoles(this.roles);
        return userEntity;
    }
}
