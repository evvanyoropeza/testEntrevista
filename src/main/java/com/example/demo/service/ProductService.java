package com.example.demo.service;

import com.example.demo.dto.ProductResponseDTO;
import com.example.demo.entity.Product;
import com.example.demo.exception.InsufficientStockException;
import com.example.demo.exception.ProductNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.demo.repository.ProductRepository;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;

    public ProductResponseDTO getStock(Long productId) {

        Product product = repository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));

        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getStock()
        );
    }

    public void decreaseStock(Long productId, Integer quantity) {

        Product product = repository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));

        if (product.getStock() < quantity) {
            throw new InsufficientStockException("Not enough stock");
        }

        product.setStock(product.getStock() - quantity);

        repository.save(product);
    }
}