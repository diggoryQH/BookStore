package com.ecomproject.repository;

import com.ecomproject.entity.Cart;
import com.ecomproject.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Integer> {
    List<CartItem> findByCartId(int cartId);
    CartItem findById(int id);
}
