package com.example.wms.dto;

import lombok.Data;

@Data
public class ReceiveStockRequest {
    private Long productId;
    private Integer quantity;
}