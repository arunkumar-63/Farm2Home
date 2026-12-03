package com.fame.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fame.entity.Reviews;

@Repository
public interface ReviewsRepo extends JpaRepository<Reviews, Integer> {

}
