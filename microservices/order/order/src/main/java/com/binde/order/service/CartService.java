package com.binde.order.service;



import com.binde.order.dto.CartItemRequest;
import com.binde.order.model.CartItem;

import java.util.List;

public interface CartService {
    boolean addToCart(Long userId, CartItemRequest request);

    boolean deleteFromCart(Long userId, Long productId);

    List<CartItem> getCart(Long userId);

    void clearCart(Long userId);
}
