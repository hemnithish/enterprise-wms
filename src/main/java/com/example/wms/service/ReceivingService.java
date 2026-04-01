package com.example.wms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.wms.dto.ReceiveStockRequest;
import com.example.wms.entity.InventoryItem;
import com.example.wms.entity.Product;
import com.example.wms.entity.StorageBin;
import com.example.wms.repository.InventoryItemRepository;
import com.example.wms.repository.ProductRepository;
import com.example.wms.repository.StorageBinRepository;

@Service
public class ReceivingService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private StorageBinRepository storageBinRepository;
    @Autowired
    private InventoryItemRepository inventoryItemRepository;

    @Transactional
    public InventoryItem receiveShipment(ReceiveStockRequest request) {
        // 1. Verify the product exists in our catalog
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Receiving Failed: Product ID " + request.getProductId() + " not found."));

        // 2. Putaway Algorithm Step A: Check if we already have this product in a bin
        Optional<InventoryItem> existingInventory = inventoryItemRepository.findByProduct(product).stream().findFirst();

        if (existingInventory.isPresent()) {
            // Logic: Consolidate stock. Add new quantity to the existing bin.
            InventoryItem item = existingInventory.get();
            item.setQuantity(item.getQuantity() + request.getQuantity());
            return inventoryItemRepository.save(item);
        } else {
            // 3. Putaway Algorithm Step B: Product is new to the floor. Find an empty bin.
            List<StorageBin> emptyBins = storageBinRepository.findEmptyBins();
            
            if (emptyBins.isEmpty()) {
                // Because of @Transactional, throwing this exception rolls back any pending database changes!
                throw new RuntimeException("Receiving Failed: Warehouse is at maximum capacity. No empty bins available.");
            }

            StorageBin targetBin = emptyBins.get(0); // Take the first available empty bin

            // 4. Create the new inventory mapping
            InventoryItem newItem = new InventoryItem();
            newItem.setProduct(product);
            newItem.setStorageBin(targetBin);
            newItem.setQuantity(request.getQuantity());
            
            return inventoryItemRepository.save(newItem);
        }
    }
}