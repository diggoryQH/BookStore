package com.ecomproject.repository;

import com.ecomproject.entity.Users;
import com.ecomproject.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepository extends JpaRepository<Cart, Integer> {
    Cart findById(int id);
    Cart findByUser(Users users);
}
