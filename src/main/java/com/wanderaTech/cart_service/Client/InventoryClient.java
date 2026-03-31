package com.wanderaTech.cart_service.Client;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@RequiredArgsConstructor
@Service
public class InventoryClient {

    private final WebClient.Builder webClient;
//calls the inventory service to check the stock before placing product to cart
    public boolean checkStock(String productId, int quantity) {

        return Boolean.TRUE.equals(
                webClient
                        .baseUrl("http://inventory-service")
                        .build()
                        .get()
                        .uri("/api/v1/inventory/checkStock/{productId}/{quantity}",
                                productId, quantity)
                        .retrieve()
                        .bodyToMono(Boolean.class)
                        .block()
        );
    }
}

