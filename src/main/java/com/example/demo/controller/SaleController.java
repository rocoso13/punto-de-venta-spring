package com.example.demo.controller;

import com.example.demo.dto.SaleRequestDto;
import com.example.demo.model.Sale;
import com.example.demo.service.SaleService;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sales")
@RequiredArgsConstructor
public class SaleController {
    private final SaleService saleService;

    @PostMapping
    public ResponseEntity<Sale> createSale(@RequestBody SaleRequestDto saleRequestDto) {
        try {
            Sale newSale = saleService.createSale(saleRequestDto);
            return ResponseEntity.ok(newSale);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null); // Idealmente, devolver un DTO de error
        }
    }

    @GetMapping("/history")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public Page<Sale> getAllSales(Pageable pageable) {
        System.out.println("esto imprime perrio");
        System.out.println(saleService.getAllSales(pageable));
        return saleService.getAllSales(pageable);
    }
}