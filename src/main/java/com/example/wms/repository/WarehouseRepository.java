package com.example.wms.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.wms.entity.Warehouse;

public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {}
