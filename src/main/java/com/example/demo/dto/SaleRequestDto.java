package com.example.demo.dto;

import lombok.Data;
import java.util.List;

@Data
public class SaleRequestDto {
    private Long clientId;
    private String paymentMethod;
    private List<SaleItemDto> items;

    @Data
    public static class SaleItemDto {
        private Long productId;
        private int quantity;
    }
}