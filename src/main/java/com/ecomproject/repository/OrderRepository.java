package com.ecomproject.repository;

import com.ecomproject.entity.Orders;
import com.ecomproject.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Orders, Integer> {
    List<Orders> findByUsers(Users user);
    Optional<Orders> findById(int id);
}
