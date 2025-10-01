package com.study.user.modules.repository.users;

import com.study.user.modules.models.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserEntityRepository extends JpaRepository<UserEntity,UUID> {

    Optional<UserEntity> findByEmail(String email);

    @Query(value = "SELECT * FROM user_db u WHERE :role = ANY(u.roles)", nativeQuery = true)
    List<UserEntity> findByRole(@Param("role") String role);

}
