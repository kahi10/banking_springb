package com.example.banking.infrastructure.driving.rest;

import com.example.banking.domain.model.Client;
import com.example.banking.domain.model.User;
import com.example.banking.domain.usecase.CreateUser;
import com.example.banking.domain.usecase.FindUser;
import com.example.banking.infrastructure.driving.rest.dto.AuthResponse;
import com.example.banking.infrastructure.driving.rest.dto.LoginRequest;
import com.example.banking.infrastructure.driving.rest.dto.RegisterRequest;
import com.example.banking.infrastructure.driving.rest.security.JwtTokenService;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final CreateUser createUser;
    private final FindUser findUser;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenService jwt;

    public AuthController(CreateUser createUser, PasswordEncoder passwordEncoder, JwtTokenService jwt, FindUser findUser) {
        this.createUser = createUser;
        this.passwordEncoder = passwordEncoder;
        this.jwt = jwt;
        this.findUser = findUser;
    }

    @ResponseStatus(CREATED)
    @PostMapping("/register")
    public AuthResponse register(@RequestBody @Valid RegisterRequest request) {
        var user = createUser.create(
                new User.Login(request.login()),
                new User.Password(passwordEncoder.encode(request.password())),
                new Client.Name(request.lastName()),
                new Client.Name(request.firstName())
        );
        String token = jwt.generate(
                request.login().toLowerCase(),
                Map.of(
                        "login",
                        request.login().toLowerCase(),
                        "clientId",
                        user.clientId().id().toString()
                )
        );
        return new AuthResponse(token, request.login().toLowerCase(), user.clientId().id().toString());
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        var user = findUser.by(new User.Login(request.login()), new User.Password(request.password()));
        String token = jwt.generate(
                user.login().value(),
                Map.of("login", user.login().value(), "clientId", user.clientId().id().toString())
        );
        return new AuthResponse(token, user.login().value(), user.clientId().id().toString());
    }
}
