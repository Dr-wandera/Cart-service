package com.wanderaTech.cart_service.Controller;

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

    @PostMapping("/{customerId}")
    @ResponseStatus(HttpStatus.OK)
    public String addToCart(
            @PathVariable String customerId,
            @Valid @RequestBody CartRequest cartRequest) {

        cartServiceImplementation.addItemToCart(customerId, cartRequest);
        return "Product added to cart";
    }
    @GetMapping("/{customerId}")
    public List<CartItem> getCart(@PathVariable String customerId) {

        return cartServiceImplementation.getCustomerCart(customerId);
    }

    @DeleteMapping("/{customerId}/{productId}")
    @ResponseStatus(HttpStatus.OK)
    public String removeItem(
            @PathVariable String customerId,
            @PathVariable String productId) {

        cartServiceImplementation.removeItemFromCart(customerId,productId);
        return ("Item removed from cart");
    }

    @DeleteMapping("/{customerId}")
    @ResponseStatus(HttpStatus.OK)
    public String clearCart(@PathVariable String customerId) {

        cartServiceImplementation.clearCartItems(customerId);
        return ("Cart cleared");
    }
}
