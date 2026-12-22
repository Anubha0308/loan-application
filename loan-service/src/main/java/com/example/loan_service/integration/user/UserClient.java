package com.example.loan_service.integration.user;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class UserClient {

    private final RestClient restClient;

    public UserClient(RestClient userRestClient) {
        this.restClient = userRestClient;
    }

    public UserResponseDTO getUserByEmail(String email) {

        return restClient.get()
                .uri("/api/users/email/{email}", email)
                .retrieve()
                .body(UserResponseDTO.class);
    }
}
