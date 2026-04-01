package com.example.wms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.wms.dto.ReceiveStockRequest;
import com.example.wms.entity.InventoryItem;
import com.example.wms.service.ReceivingService;

@RestController
@RequestMapping("/api/receiving")
public class ReceivingController {

    @Autowired
    private ReceivingService receivingService;

    @PostMapping("/shipment")
    public ResponseEntity<?> receiveShipment(@RequestBody ReceiveStockRequest request) {
        try {
            InventoryItem processedItem = receivingService.receiveShipment(request);
            return ResponseEntity.ok(processedItem);
        } catch (RuntimeException e) {
            // Return a 400 Bad Request with the error message (e.g., "Warehouse is full")
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}