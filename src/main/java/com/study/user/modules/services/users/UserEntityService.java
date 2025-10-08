package com.study.user.modules.services.users;

import com.study.user.modules.models.UserEntity;
import com.study.user.modules.repository.users.UserEntityRepository;
import com.study.user.modules.validations.UserEntityValidator;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserEntityService {

    private final UserEntityRepository userEntityRepository;
    private final UserEntityValidator userEntityValidator;
    private final PasswordEncoder encoder;

    public UserEntityService(UserEntityRepository userEntityRepository, UserEntityValidator userEntityValidator, PasswordEncoder encoder) {
        this.userEntityRepository = userEntityRepository;
        this.userEntityValidator = userEntityValidator;
        this.encoder = encoder;
    }

    public UserEntity save(UserEntity user){
        this.userEntityValidator.validateUniqueUserEntity(user);
        user.setPassword(this.encoder.encode(user.getPassword()));
        return this.userEntityRepository.save(user);
    }

    public Optional<UserEntity> getById(UUID uuid) {
        return this.userEntityRepository.findById(uuid);
    }

    public UserEntity update(UserEntity userEntity){
        if(userEntity.getId() == null)
            throw new IllegalArgumentException("This user is not saved in the database.");

        this.userEntityValidator.validateUniqueUserEntity(userEntity);
        return this.userEntityRepository.save(userEntity);
    }

    public List<UserEntity> findByRole(String role){
        return this.userEntityRepository.findByRole(role.toUpperCase());
    }

    public void delete(UserEntity userEntity) {
        this.userEntityRepository.delete(userEntity);
    }
}
