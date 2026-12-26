package com.hookrelay.service;

import com.hookrelay.dto.request.CreateClientRequest;
import com.hookrelay.dto.response.ClientResponse;
import com.hookrelay.entity.Client;
import com.hookrelay.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.UUID;

import java.security.SecureRandom;
import java.util.Base64;

//Service annotation tells it that make its bean and it holds the business logic.
@Service
@RequiredArgsConstructor
public class ClientService {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
//    lombok only add uninitialised final instance field and non-null field into constructor
    private final ClientRepository clientRepository;


    public ClientResponse registerClient(CreateClientRequest request) {
    if(clientRepository.existsByEmail(request.email())) {
        throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
    }

    Client client  = Client.builder()
            .name(request.name())
            .email(request.email())
            .apiKey(generateApiKey())
            .build();

    Client saved = clientRepository.save(client);

    return new ClientResponse(
            saved.getUuid(),
            saved.getName(),
            saved.getApiKey(),
            saved.getApiKey(),
            saved.getCreatedAt()
    );
    }

    private String generateApiKey() {
        byte[] bytes = new byte[24];
        SECURE_RANDOM.nextBytes(bytes);
        return "hr_live" + Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}
