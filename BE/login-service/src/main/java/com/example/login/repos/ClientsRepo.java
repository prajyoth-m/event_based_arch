package com.example.login.repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.login.entities.Client;

public interface ClientsRepo extends JpaRepository<Client, String> {
    Optional<Client> findByClientId(String clientId);
}
