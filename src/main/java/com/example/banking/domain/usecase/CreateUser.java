package com.example.banking.domain.usecase;

import com.example.banking.domain.model.Client;
import com.example.banking.domain.model.User;
import com.example.banking.domain.port.UserRepository;

public class CreateUser {
    private final UserRepository userRepository;
    private final CreateClient createClient;

    public CreateUser(UserRepository userRepository, CreateClient createClient) {
        this.userRepository = userRepository;
        this.createClient = createClient;
    }

    public User create(User.Login login, User.Password password, Client.Name lastName, Client.Name firstName) {
        if (userRepository.existsByLogin(login)) {
            throw new UserAlreadyExistsException(login);
        }
        var client = createClient.create(lastName, firstName);
        var userId = new User.Id();

        return userRepository.add(new User(userId, login, password, client.id()));
    }

    public static class UserAlreadyExistsException extends RuntimeException {
        public UserAlreadyExistsException(User.Login login) {
            super("User already exists: " + login.value());
        }
    }
}
