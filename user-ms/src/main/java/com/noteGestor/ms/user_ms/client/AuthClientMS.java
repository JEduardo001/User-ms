package com.noteGestor.ms.user_ms.client;

import com.noteGestor.ms.user_ms.dto.DtoResponseApi;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class AuthClientMS {

    private final WebClient webClient;

    public AuthClientMS(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("http://localhost:5000").build();
    }

    public DtoResponseApi getUser(Long idUser) {
        return webClient.get()
                .uri("/auth/getAuthUser/{idUser}", idUser)
                .retrieve()
                .bodyToMono(DtoResponseApi.class)
                .block();
    }


}
