package com.example.wms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.wms.entity.InventoryItem;
import com.example.wms.entity.Product;

public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long> {
    // Finds all inventory records for a specific product
    List<InventoryItem> findByProduct(Product product);
}