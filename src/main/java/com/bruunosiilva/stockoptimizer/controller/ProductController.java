package com.bruunosiilva.stockoptimizer.controller;

import com.bruunosiilva.stockoptimizer.dto.ApiResponse;
import com.bruunosiilva.stockoptimizer.dto.ProductDTO;
import com.bruunosiilva.stockoptimizer.model.Product;
import com.bruunosiilva.stockoptimizer.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ApiResponse<Product>> create(@RequestBody @Valid ProductDTO dto) {
        Product product = productService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(product, "Produto cadastrado com sucesso"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Product>>> findAll() {
        List<Product> products = productService.findAll();
        return ResponseEntity.ok(ApiResponse.success(products, "Produtos listados com sucesso"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> findById(@PathVariable Long id) {
        Product product = productService.findById(id);
        return ResponseEntity.ok(ApiResponse.success(product, "Produto encontrado"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> update(@PathVariable Long id,
                                                       @RequestBody @Valid ProductDTO dto) {
        Product product = productService.update(id, dto);
        return ResponseEntity.ok(ApiResponse.success(product, "Produto atualizado com sucesso"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Produto removido com sucesso"));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<List<Product>>> findByCategory(@PathVariable String category) {
        List<Product> products = productService.findByCategory(category);
        return ResponseEntity.ok(ApiResponse.success(products, "Produtos listados por categoria"));
    }
}