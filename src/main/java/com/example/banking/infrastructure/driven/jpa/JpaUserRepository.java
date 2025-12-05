package com.example.banking.infrastructure.driven.jpa;

import com.example.banking.domain.model.Client;
import com.example.banking.domain.model.User;
import com.example.banking.domain.port.UserRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaUserRepository implements UserRepository {
    private final JpaUserSpringRepository springRepository;

    public JpaUserRepository(JpaUserSpringRepository springRepository) {
        this.springRepository = springRepository;
    }

    private UserEntity toEntity(User user) {
        UserEntity entity = new UserEntity();
        entity.setId(user.id().id().toString());
        entity.setClientId(user.clientId().id().toString());
        entity.setLogin(user.login().value());
        entity.setPassword(user.password().value());
        return entity;
    }

    private User toDomain(UserEntity entity) {
        return new User(
                User.Id.from(entity.getId()),
                new User.Login(entity.getLogin()),
                new User.Password(entity.getPassword()),
                Client.Id.from(entity.getClientId())
        );
    }

    @Override
    public User add(User user) {
        return toDomain(springRepository.save(toEntity(user)));
    }

    @Override
    public boolean existsByLogin(User.Login login) {
        return springRepository.existsByLogin(login.value());
    }

    @Override
    public Optional<User> findByLogin(User.Login login) {
        return springRepository.findByLogin(login.value()).map(this::toDomain);
    }
}
