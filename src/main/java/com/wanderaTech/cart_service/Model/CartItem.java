package com.wanderaTech.cart_service.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItem implements Serializable {
    private String productId;
    private String productName;
    private Integer quantity;
    private Double price;
    private String userId;
}

