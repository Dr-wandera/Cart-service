package com.wanderaTech.cart_service.service;

import com.wanderaTech.cart_service.CartDto.CartRequest;
import com.wanderaTech.cart_service.Model.CartItem;
import jakarta.validation.Valid;

import java.util.List;

public interface CartServiceInterface {
    String addItemToCart(String customerId, @Valid CartRequest cartRequest);

    List<CartItem> getCustomerCart(String customerId);

    void removeItemFromCart(String customerId, String productId);

    void clearCartItems(String customerId);
}
