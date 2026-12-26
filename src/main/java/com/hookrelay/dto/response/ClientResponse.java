package com.hookrelay.dto.response;

import java.util.UUID;
import java.time.Instant;

public record ClientResponse(
        UUID uuid ,
        String name,
        String email,
        String apiKey,
        Instant createdAt
) {
}
