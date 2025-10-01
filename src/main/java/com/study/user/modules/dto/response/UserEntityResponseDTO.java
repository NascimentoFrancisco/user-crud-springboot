package com.study.user.modules.dto.response;

import com.study.user.modules.models.UserEntity;

import java.util.List;
import java.util.UUID;

public record UserEntityResponseDTO(
        UUID id,
        String name,
        String email,
        List<String> roles
) {

    public static UserEntityResponseDTO toUserEntityResponseDTO(UserEntity userEntity){
        return new UserEntityResponseDTO(
                userEntity.getId(), userEntity.getName(), userEntity.getEmail(), userEntity.getRoles()
        );
    }

}
