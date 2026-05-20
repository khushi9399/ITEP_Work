package com.info.springapi.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.info.springapi.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer>{
   
}
