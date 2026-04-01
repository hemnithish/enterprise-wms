package com.example.wms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.wms.entity.StorageBin;
import com.example.wms.repository.StorageBinRepository;

@RestController
@RequestMapping("/api/storage-bins") // Matches your Postman URL
public class StorageBinController {

    @Autowired
    private StorageBinRepository storageBinRepository;

    @GetMapping
    public List<StorageBin> getAllStorageBins() {
        return storageBinRepository.findAll();
    }

    @PostMapping
    public StorageBin createStorageBin(@RequestBody StorageBin storageBin) {
        return storageBinRepository.save(storageBin);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StorageBin> getStorageBinById(@PathVariable Long id) {
        return storageBinRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}