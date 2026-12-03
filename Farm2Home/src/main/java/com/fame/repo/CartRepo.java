package com.fame.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fame.entity.Cart;

@Repository
public interface CartRepo extends JpaRepository<Cart, Integer> {
	
}
