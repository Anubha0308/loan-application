package com.example.loan_service.integration.user;

import com.example.loan_service.dto.ApiResponse;
import com.example.loan_service.exception.UserNotFoundException;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class UserClient {

    private final RestClient restClient;

    public UserClient(RestClient userRestClient) {
        this.restClient = userRestClient;
    }

    public UserResponseDTO getUserByEmail(String email) {

        ApiResponse<UserResponseDTO> response = restClient.get()
                .uri("/api/users/get-info/{email}", email)
                .retrieve()
                .body(new ParameterizedTypeReference<ApiResponse<UserResponseDTO>>() {});
        if(!response.isSuccess()){
            throw new UserNotFoundException("User not found: " + response.getMessage());
        }
        if (response == null || !response.isSuccess() || response.getData() == null) {
            throw new IllegalStateException("User service returned an unsuccessful response.");
        }

        return response.getData();
    }
}
