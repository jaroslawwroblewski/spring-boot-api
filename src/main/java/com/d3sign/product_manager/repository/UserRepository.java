package com.d3sign.product_manager.repository;

import com.d3sign.product_manager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Integer> {

}
