package com.fame.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fame.entity.Deliveries;

@Repository
public interface DeliveriesRepo extends JpaRepository<Deliveries, Integer> {

}
