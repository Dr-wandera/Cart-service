package com.wanderaTech.cart_service.Client;

import com.wanderaTech.cart_service.CartDto.ProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class ProductClient {

    private final WebClient.Builder webClientBuilder;

    public ProductResponse getProduct(String productId) {

        return webClientBuilder
                .baseUrl("http://product-service")
                .build()
                .get()
                .uri("/api/v1/product/{productId}", productId)
                .retrieve()
                .bodyToMono(ProductResponse.class)
                .block();
    }
}

