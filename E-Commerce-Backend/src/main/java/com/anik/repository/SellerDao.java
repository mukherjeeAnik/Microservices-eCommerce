package com.anik.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anik.models.Seller;

public interface SellerDao extends JpaRepository<Seller, Integer> {
	
	Optional<Seller> findByMobile(String mobile);
	
}
