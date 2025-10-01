package com.study.user.modules.controllers.users;

import com.study.user.modules.dto.request.UserEntityRequestDto;
import com.study.user.modules.dto.request.UserEntityToUpdateRequestDto;
import com.study.user.modules.dto.response.UserEntityResponseDTO;
import com.study.user.modules.models.UserEntity;
import com.study.user.modules.services.users.UserEntityService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@RestController
@RequestMapping("users")
public class UserEntityController {

    private final UserEntityService userEntityService;

    public UserEntityController(UserEntityService userEntityService) {
        this.userEntityService = userEntityService;
    }

    @PostMapping
    public ResponseEntity<Object> save(@RequestBody @Valid UserEntityRequestDto userEntityDto){
        UserEntity userEntity = this.userEntityService.save(userEntityDto.toEntity());
        UserEntityResponseDTO userEntityResponseDTO = UserEntityResponseDTO.toUserEntityResponseDTO(userEntity);

        return ResponseEntity.status(HttpStatus.CREATED).body(userEntityResponseDTO);
    }

    @GetMapping("{id}")
    public ResponseEntity<UserEntityResponseDTO> getById(@PathVariable("id") String id){
        UUID uuid = UUID.fromString(id);
        return this.userEntityService.getById(uuid).map( userEntity -> {
            UserEntityResponseDTO userEntityResponseDTO = UserEntityResponseDTO
                    .toUserEntityResponseDTO(userEntity);

            return ResponseEntity.ok(userEntityResponseDTO);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("by-role/{role}")
    public ResponseEntity<Object> getByRole(@PathVariable("role") String role){
        List<UserEntity> userEntities = this.userEntityService.findByRole(role);

        List<UserEntityResponseDTO> userEntityResponseDTOS = userEntities.stream()
                .map(userEntity -> UserEntityResponseDTO.toUserEntityResponseDTO(userEntity))
                .toList();

        return ResponseEntity.ok(userEntityResponseDTOS);
    }

    @PutMapping("{id}")
    public ResponseEntity<UserEntityResponseDTO> updateUserEntity(
            @PathVariable("id") String id, @RequestBody @Valid UserEntityToUpdateRequestDto userEntityRequestDto
    ){
        UUID uuid = UUID.fromString(id);
        Optional<UserEntity> foundedUserEntity = this.userEntityService.getById(uuid);
        if(foundedUserEntity.isEmpty())
            return ResponseEntity.notFound().build();

        UserEntity userEntity = foundedUserEntity.get();
        userEntity.setName(userEntityRequestDto.name());
        userEntity.setEmail(userEntityRequestDto.email());

        return ResponseEntity.ok(
                UserEntityResponseDTO.toUserEntityResponseDTO(this.userEntityService.update(userEntity))
        );

    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") String id){
        UUID uuid = UUID.fromString(id);
        Optional<UserEntity> userEntity = this.userEntityService.getById(uuid);

        if(userEntity.isEmpty())
            return ResponseEntity.notFound().build();

        this.userEntityService.delete(userEntity.get());
        return ResponseEntity.noContent().build();
    }

}
