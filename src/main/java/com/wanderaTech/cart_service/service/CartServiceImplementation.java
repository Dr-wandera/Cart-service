package com.wanderaTech.cart_service.service;

import com.wanderaTech.cart_service.CartDto.CartRequest;
import com.wanderaTech.cart_service.CartDto.ProductResponse;
import com.wanderaTech.cart_service.Client.InventoryClient;
import com.wanderaTech.cart_service.Client.ProductClient;
import com.wanderaTech.cart_service.Model.CartItem;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImplementation implements CartServiceInterface {

    private final RedisTemplate<String, Object> redisTemplate;
    private final ProductClient productClient;
    private  final InventoryClient inventoryClient;

    private static final String CART_PREFIX = "cart:";
    private static final long CART_TTL_DAYS = 1;

    private String getCartKey(String customerId) {
        return CART_PREFIX + customerId;
    }

    @Override
    public String addItemToCart(String customerId, CartRequest cartRequest) {

        String key = getCartKey(customerId);

        // Fetch product details from product-service (webClient)
        ProductResponse product =
                productClient.getProduct(cartRequest.getProductId());

        //this check if the stock is enough for the quantity passed if not enough denied to add the product in the cart
           boolean stockAvailable= inventoryClient.checkStock(cartRequest.getProductId(),cartRequest.getQuantity());
        if (!stockAvailable) {
            throw  new RuntimeException("Stock is not enough for the quantity passed");
        }

        if (product == null) {
            throw new RuntimeException("Product not found");
        }

        HashOperations<String, String, CartItem> hashOps =
                redisTemplate.opsForHash();

        CartItem existingItem =
                hashOps.get(key, cartRequest.getProductId());

        if (existingItem != null) {
            existingItem.setQuantity(
                    existingItem.getQuantity() + cartRequest.getQuantity());
            hashOps.put(key, cartRequest.getProductId(), existingItem);
        } else {

            // Build cart item
            CartItem item = new CartItem(
                    product.getProductId(),
                    product.getProductName(),
                    cartRequest.getQuantity(),
                    product.getPrice(),
                    product.getSellerId()
            );

            hashOps.put(key, cartRequest.getProductId(), item);
        }

        redisTemplate.expire(key, Duration.ofDays(CART_TTL_DAYS));
        return key;
    }

    @Override
    public List<CartItem> getCustomerCart(String customerId) {

        String key = getCartKey(customerId);

        HashOperations<String, String, CartItem> hashOps =
                redisTemplate.opsForHash();

        return new ArrayList<>(hashOps.values(key));
    }

    @Override
    public void removeItemFromCart(String customerId, String productId) {

        String key = getCartKey(customerId);
        redisTemplate.opsForHash().delete(key, productId);
    }

    @Override
    public void clearCartItems(String customerId) {

        redisTemplate.delete(getCartKey(customerId));
    }
}
