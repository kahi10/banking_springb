package com.example.banking.domain.usecase;

import com.example.banking.domain.model.User;
import com.example.banking.domain.port.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

public class FindUser {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public FindUser(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User by(User.Login login, User.Password password) {
        var userTmp = userRepository.findByLogin(login);
        if (userTmp.isEmpty()) {
            throw new UserNotFoundException(login);
        }
        var user = userTmp.get();
        if (!passwordEncoder.matches(password.value(), user.password().value())) {
            throw new InvalidLoginException(login);
        }
        return user;
    }

    public static class UserNotFoundException extends RuntimeException {
        public UserNotFoundException(User.Login login) {
            super("User not found: " + login.value());
        }
    }

    public static class InvalidLoginException extends RuntimeException {
        public InvalidLoginException(User.Login login) {
            super("Invalid login: " + login.value());
        }
    }
}
