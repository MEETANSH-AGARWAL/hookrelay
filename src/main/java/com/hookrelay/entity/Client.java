package com.hookrelay.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name="clients")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Client {

    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID uuid;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false,unique = true)
    private String email;

    @Column(nullable = false , unique = true , name = "api_key")
    private String apiKey;

    @Column(nullable = false,updatable = false,name= "created_at")
    private Instant createdAt;

//    didn't know why it added and what is the reason of it just find out with time
    @PrePersist
    protected void onCreate(){
        this.createdAt = Instant.now();
    }
}
