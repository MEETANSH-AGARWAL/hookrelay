package com.hookrelay.Controller;

import com.hookrelay.dto.request.CreateClientRequest;
import com.hookrelay.dto.response.ClientResponse;
import com.hookrelay.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController
{
    private final ClientService clientService;

    @PostMapping
    public ResponseEntity<ClientResponse> registerClient(@Valid @RequestBody CreateClientRequest request){
        ClientResponse response = clientService.registerClient(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
