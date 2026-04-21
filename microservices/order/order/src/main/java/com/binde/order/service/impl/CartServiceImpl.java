package com.binde.order.service.impl;


import com.binde.order.dto.CartItemRequest;
import com.binde.order.model.CartItem;
import com.binde.order.repository.CartItemRepository;
import com.binde.order.service.CartService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@AllArgsConstructor
@Transactional
public class CartServiceImpl implements CartService {
    //private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;
   // private final UserRepository userRepository;

    @Override
    public boolean addToCart(Long userId, CartItemRequest request) {
//        Optional<Product> product = productRepository.findById((request.getProductId()));
//        if (product.isEmpty())
//            return false;
//
//        Product newProduct = product.get();
//        if (newProduct.getStockQuantity() < request.getQuantity())
//            return false;
//
//        Optional<User> user = userRepository.findById(Long.valueOf(userId));
//        if (user.isEmpty())
//            return false;
//        User newUser = user.get();
        CartItem cartItem = cartItemRepository.findByUserIdAndProductId(userId, request.getProductId());
        if (cartItem != null) {
            cartItem.setQuantity(cartItem.getQuantity() + request.getQuantity());
            cartItem.setPrice(BigDecimal.valueOf(100.00));
            cartItemRepository.save(cartItem);
        } else {
            CartItem newCartItem = new CartItem();
            newCartItem.setUserId(userId);
            newCartItem.setProductId(request.getProductId());
            newCartItem.setQuantity(request.getQuantity());
            newCartItem.setPrice(BigDecimal.valueOf(100.00));
            cartItemRepository.save(newCartItem);
        }
        return true;
    }

    @Override
    public boolean deleteFromCart(Long userId, Long productId) {
       CartItem cartItem = cartItemRepository.findByUserIdAndProductId(userId, productId);
        if (cartItem != null) {
            cartItemRepository.delete(cartItem);
            return true;
        }

        return false;
    }

    @Override
    public List<CartItem> getCart(Long userId) {
     return cartItemRepository.findByUserId(userId);
    }

    @Override
    public void clearCart(Long userId) {
        cartItemRepository.deleteByUserId(userId);

    }
}
