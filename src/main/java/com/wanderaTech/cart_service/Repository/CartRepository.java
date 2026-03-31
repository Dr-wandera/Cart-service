package com.wanderaTech.cart_service.Repository;

import com.wanderaTech.cart_service.Model.CartItem;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.Duration;
import java.util.Map;

@Repository
public class CartRepository {
    private static final String KEY_PREFIX = "CART:";
    private final RedisTemplate<String, Object> redisTemplate;
    private final HashOperations<String, String, CartItem> hashOps;

    public CartRepository(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
        this.hashOps = redisTemplate.opsForHash();
    }

    public void saveItem(String customerId, CartItem item) {
        hashOps.put(KEY_PREFIX + customerId, item.getProductId(), item);
        // Optional: Set expiration for 24 hours
        redisTemplate.expire(KEY_PREFIX + customerId, Duration.ofHours(24));
    }

    public Map<String, CartItem> findAllItems(String customerId) {
        return hashOps.entries(KEY_PREFIX + customerId);
    }

    public void deleteItem(String customerId, String productId) {
        hashOps.delete(KEY_PREFIX + customerId, productId);
    }
}
