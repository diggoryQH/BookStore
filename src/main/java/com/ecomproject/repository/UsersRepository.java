package com.ecomproject.repository;

import com.ecomproject.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UsersRepository extends JpaRepository<Users,Integer> {
    List<Users> findByUserNameAndPassword(String username, String password);
    Users findByUserName(String userName);
    Users findByEmail(String email);
    Users findByUserNameOrEmail(String username, String email);
    Boolean existsByUserName(String userName);
    Boolean existsByEmail(String email);
    Users findById(int id);
}
