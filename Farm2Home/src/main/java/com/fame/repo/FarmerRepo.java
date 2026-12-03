package com.fame.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fame.entity.Farmer;

@Repository
public interface FarmerRepo extends JpaRepository<Farmer, Integer> {

}
