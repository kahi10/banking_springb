package com.example.banking.infrastructure.driven.jpa;

import com.example.banking.domain.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaAccountSpringRepository extends JpaRepository<AccountEntity, String> {

    List<AccountEntity> findByClientId(String clientId);

    boolean existsByClientId(String clientId);
}
