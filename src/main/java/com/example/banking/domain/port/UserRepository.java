package com.example.banking.domain.port;

import com.example.banking.domain.model.User;

import java.util.Optional;

public interface UserRepository {
    User add(User user);

    boolean existsByLogin(User.Login login);

    Optional<User> findByLogin(User.Login login);
}
