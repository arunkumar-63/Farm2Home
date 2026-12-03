package com.fame.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fame.entity.Payment;
@Repository
public interface PaymentRepo extends JpaRepository<Payment, Integer> {

}
