package com.example.loan_service.integration.user;

import com.example.loan_service.dto.ApiResponse;
import com.example.loan_service.exception.UserNotFoundException;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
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
                .onStatus(HttpStatusCode::is4xxClientError, (request, resp) -> {
                    throw new UserNotFoundException("Client error: " + resp.getStatusCode());
                })
                .body(new ParameterizedTypeReference<ApiResponse<UserResponseDTO>>() {});


        if (response == null || !response.isSuccess() || response.getData() == null) {
            throw new IllegalStateException("User service returned an unsuccessful response.");
        }

        return response.getData();
    }
}
//RestClient throws a RestClientException (such as HttpClientErrorException or HttpServerErrorException) when it receives a 4xx or 5xx status code
//.get() means HTTP method
//.retrieve() executes the request