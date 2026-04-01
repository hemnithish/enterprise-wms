package com.example.wms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.wms.entity.StorageBin;

public interface StorageBinRepository extends JpaRepository<StorageBin, Long> {
    // Custom JPQL query to find bins that have NO inventory items in them
    @Query("SELECT b FROM StorageBin b WHERE b.inventoryItems IS EMPTY")
    List<StorageBin> findEmptyBins();
}