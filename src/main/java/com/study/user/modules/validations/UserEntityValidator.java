package com.study.user.modules.validations;

import com.study.user.modules.exception.DuplicatedRegisterException;
import com.study.user.modules.models.UserEntity;
import com.study.user.modules.repository.users.UserEntityRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UserEntityValidator {

    private final UserEntityRepository userEntityRepository;

    public UserEntityValidator(UserEntityRepository userEntityRepository) {
        this.userEntityRepository = userEntityRepository;
    }

    public void validateUniqueUserEntity(UserEntity userEntity){
        if(this.existsUserEntity(userEntity))
            throw new DuplicatedRegisterException("A user with this email already exists.");
    }

    private boolean existsUserEntity(UserEntity userEntity){
        Optional<UserEntity> foundedUserEntity = this.userEntityRepository.findByEmail(userEntity.getEmail());

        if(userEntity.getId() == null)
            return foundedUserEntity.isPresent();

        return !userEntity.getId().equals(foundedUserEntity.get().getId()) && foundedUserEntity.isPresent();
    }


}
