package com.study.user.modules.services.auth;

import com.study.user.modules.models.UserEntity;
import com.study.user.modules.repository.users.UserEntityRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserInfoService implements UserDetailsService {

    private final UserEntityRepository userEntityRepository;

    public UserInfoService(UserEntityRepository userEntityRepository) {
        this.userEntityRepository = userEntityRepository;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<UserEntity> optionalUserEntity = this.userEntityRepository.findByEmail(username);

        if(optionalUserEntity.isEmpty())
            throw new UsernameNotFoundException("User not found with email:" + username);

        UserEntity userEntity = optionalUserEntity.get();

        List<SimpleGrantedAuthority> authorityList = userEntity.getRoles()
                .stream().map(SimpleGrantedAuthority::new).toList();
        return new User(userEntity.getEmail(), userEntity.getPassword(), authorityList);
    }
}
