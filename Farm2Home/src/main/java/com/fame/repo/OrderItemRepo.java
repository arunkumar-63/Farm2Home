package com.fame.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fame.entity.OrderItems;

@Repository
public interface OrderItemRepo extends JpaRepository<OrderItems, Integer> {

}
