package com.hookrelay.repository;

import com.hookrelay.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

//find out the real use of this class
import java.util.UUID;

// class can extend single class , implements multiple interface
//interface can extend multiple interface
public interface ClientRepository extends JpaRepository<Client, UUID> {
    boolean existsByEmail(String email);
}
