package com.fame.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fame.entity.CartItems;

@Repository
public interface CartItemsRepo extends JpaRepository<CartItems, Integer> {

}
