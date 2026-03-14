package com.bruunosiilva.stockoptimizer.service;

import com.bruunosiilva.stockoptimizer.dto.MovementDTO;
import com.bruunosiilva.stockoptimizer.exception.BusinessException;
import com.bruunosiilva.stockoptimizer.model.Product;
import com.bruunosiilva.stockoptimizer.model.StockMovement;
import com.bruunosiilva.stockoptimizer.model.StockMovement.MovementType;
import com.bruunosiilva.stockoptimizer.repository.StockMovementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockMovementService {

    private final StockMovementRepository movementRepository;
    private final ProductService productService;

    public StockMovement register(MovementDTO dto) {
        Product product = productService.findById(dto.getProductId());

        if (dto.getType() == MovementType.EXIT) {
            if (product.getQuantity() < dto.getQuantity()) {
                throw new BusinessException("Estoque insuficiente. Disponível: " + product.getQuantity());
            }
            product.setQuantity(product.getQuantity() - dto.getQuantity());
        } else {
            product.setQuantity(product.getQuantity() + dto.getQuantity());
        }

        productService.save(product);

        StockMovement movement = StockMovement.builder()
                .product(product)
                .type(dto.getType())
                .quantity(dto.getQuantity())
                .reason(dto.getReason())
                .build();

        return movementRepository.save(movement);
    }

    public List<StockMovement> findByProduct(Long productId) {
        return movementRepository.findByProductId(productId);
    }
}