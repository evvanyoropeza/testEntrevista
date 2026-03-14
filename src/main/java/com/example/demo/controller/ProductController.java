package com.example.demo.controller;

import com.example.demo.dto.ProductResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.service.ProductService;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @GetMapping("/{id}/stock")
    public ResponseEntity<ProductResponseDTO> getStock(@PathVariable Long id) {
        return ResponseEntity.ok(service.getStock(id));
    }

    @PutMapping("/{id}/decrease")
    public ResponseEntity<Void> decreaseStock(
            @PathVariable Long id,
            @RequestParam Integer quantity) {

        service.decreaseStock(id, quantity);
        return ResponseEntity.ok().build();
    }
}
