package com.wanderaTech.cart_service.Controller;

import com.wanderaTech.cart_service.CartDto.CartItemResponse;
import com.wanderaTech.cart_service.CartDto.CartRequest;
import com.wanderaTech.cart_service.Model.CartItem;
import com.wanderaTech.cart_service.service.CartServiceImplementation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/cart")
public class CartController {
    private final CartServiceImplementation  cartServiceImplementation;

    @PostMapping("/addItem")
    @ResponseStatus(HttpStatus.OK)
    public String addToCart(
            @RequestHeader("X-User-Id") String userId,
            @Valid @RequestBody CartRequest cartRequest) {

        cartServiceImplementation.addItemToCart(userId, cartRequest);
        return "Product added to cart";
    }
    @GetMapping("/get/cartItem")
    public List<CartItem> getCart(@RequestHeader("X-User-Id") String userId ) {

        return cartServiceImplementation.getCustomerCart(userId);
    }

    @DeleteMapping("/{productId}")
    @ResponseStatus(HttpStatus.OK)
    public String removeItem(
            @RequestHeader("X-User-Id") String userId,
            @PathVariable String productId) {

        cartServiceImplementation.removeItemFromCart(userId,productId);
        return ("Item removed from cart");
    }

    @DeleteMapping("/delete")
    @ResponseStatus(HttpStatus.OK)
    public String clearCart(@RequestHeader("X-User-Id") String userId) {

        cartServiceImplementation.clearCartItems(userId);
        return ("Cart cleared");
    }
}
