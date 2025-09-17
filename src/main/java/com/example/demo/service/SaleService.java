package com.example.demo.service;

import com.example.demo.dto.SaleRequestDto;
import com.example.demo.model.*;
import com.example.demo.repository.ClientRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.SaleRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SaleService {
    private final SaleRepository saleRepository;
    private final ProductRepository productRepository;
    private final ClientRepository clientRepository;

    @Transactional
    public Sale createSale(SaleRequestDto saleRequest) {
        Sale sale = new Sale();
        sale.setDate(LocalDateTime.now());
        sale.setPaymentMethod(saleRequest.getPaymentMethod());

        if (saleRequest.getClientId() != null) {
            Client client = clientRepository.findById(saleRequest.getClientId()).orElse(null);
            sale.setClient(client);
        }

        List<SaleItem> saleItems = new ArrayList<>();
        double total = 0;

        for (SaleRequestDto.SaleItemDto itemDto : saleRequest.getItems()) {
            Product product = productRepository.findById(itemDto.getProductId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + itemDto.getProductId()));

            if (product.getStock() < itemDto.getQuantity()) {
                throw new RuntimeException("Stock insuficiente para: " + product.getName());
            }

            product.setStock(product.getStock() - itemDto.getQuantity());
            productRepository.save(product);

            SaleItem saleItem = new SaleItem();
            saleItem.setProduct(product);
            saleItem.setQuantity(itemDto.getQuantity());
            saleItem.setPriceAtSale(product.getPrice());
            saleItem.setSale(sale);
            
            saleItems.add(saleItem);
            total += saleItem.getPriceAtSale() * saleItem.getQuantity();
        }

        sale.setItems(saleItems);
        sale.setTotal(total);

        return saleRepository.save(sale);
    }
    
    public Page<Sale> getAllSales(Pageable pageable) {
        return saleRepository.findAll(pageable);
    }
}