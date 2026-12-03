package com.fame.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fame.entity.Products;
import java.util.List;
import java.util.Optional;


@Repository
public interface ProductRepo extends JpaRepository<Products, Integer> {
	Optional<Products> findByProductName(String productName);
}
