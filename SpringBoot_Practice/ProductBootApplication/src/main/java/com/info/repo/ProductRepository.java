package com.info.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.info.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer>{

}
