package com.example.wms.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.wms.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {}
