package com.chandan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chandan.model.Product;

public interface ProductRepo extends JpaRepository<Product, Integer> {

}
