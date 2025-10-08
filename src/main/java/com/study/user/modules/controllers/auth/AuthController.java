package com.study.user.modules.controllers.auth;

import com.study.user.modules.dto.request.AuthRequestDTO;
import com.study.user.modules.dto.response.JwtResponseDTO;
import com.study.user.modules.services.auth.AuthenticationService;
import com.study.user.modules.services.auth.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.nio.file.attribute.UserPrincipalNotFoundException;

@RestController()
@RequestMapping("/auth")
public class AuthController {

    //private final JwtService jwtService;
    //private final AuthenticationManager authenticationManager;
    private final AuthenticationService authenticationService;

    public AuthController(AuthenticationService authenticationService) {
        //this.jwtService = jwtService;
        //this.authenticationManager = authenticationManager;
        this.authenticationService = authenticationService;
    }

    @PostMapping
    public ResponseEntity<Object> authenticateAndGetToken(@RequestBody AuthRequestDTO authRequestDTO){
        //Authentication authentication = this.authenticationManager.authenticate(
        //    new UsernamePasswordAuthenticationToken(
        //        authRequestDTO.email(), authRequestDTO.password()
        //    )
        //);

        JwtResponseDTO jwtResponseDTO = new JwtResponseDTO(
            this.authenticationService.authenticateAndGenerateAccessToken(
                    authRequestDTO.email(), authRequestDTO.password()
            )
        );
        return ResponseEntity.ok(jwtResponseDTO);

    }

}
