package com.bruunosiilva.stockoptimizer.service;

import com.bruunosiilva.stockoptimizer.dto.ProductDTO;
import com.bruunosiilva.stockoptimizer.exception.BusinessException;
import com.bruunosiilva.stockoptimizer.model.Product;
import com.bruunosiilva.stockoptimizer.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product create(ProductDTO dto) {
        if (productRepository.existsBySku(dto.getSku())) {
            throw new BusinessException("SKU já cadastrado: " + dto.getSku());
        }

        Product product = Product.builder()
                .name(dto.getName())
                .sku(dto.getSku())
                .category(dto.getCategory())
                .quantity(dto.getQuantity())
                .minimumStock(dto.getMinimumStock())
                .unitPrice(dto.getUnitPrice())
                .build();

        return productRepository.save(product);
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Produto não encontrado: " + id));
    }

    public Product update(Long id, ProductDTO dto) {
        Product product = findById(id);

        if (!product.getSku().equals(dto.getSku()) && productRepository.existsBySku(dto.getSku())) {
            throw new BusinessException("SKU já cadastrado: " + dto.getSku());
        }

        product.setName(dto.getName());
        product.setSku(dto.getSku());
        product.setCategory(dto.getCategory());
        product.setQuantity(dto.getQuantity());
        product.setMinimumStock(dto.getMinimumStock());
        product.setUnitPrice(dto.getUnitPrice());

        return productRepository.save(product);
    }

    public void delete(Long id) {
        Product product = findById(id);
        productRepository.delete(product);
    }

    public List<Product> findByCategory(String category) {
        return productRepository.findByCategory(category);
    }
    public Product save(Product product) {
        return productRepository.save(product);
    }

}