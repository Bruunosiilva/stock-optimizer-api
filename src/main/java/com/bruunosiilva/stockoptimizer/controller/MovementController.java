package com.bruunosiilva.stockoptimizer.controller;

import com.bruunosiilva.stockoptimizer.dto.ApiResponse;
import com.bruunosiilva.stockoptimizer.dto.MovementDTO;
import com.bruunosiilva.stockoptimizer.model.StockMovement;
import com.bruunosiilva.stockoptimizer.service.StockMovementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movements")
@RequiredArgsConstructor
public class MovementController {

    private final StockMovementService movementService;

    @PostMapping
    public ResponseEntity<ApiResponse<StockMovement>> register(@RequestBody @Valid MovementDTO dto) {
        StockMovement movement = movementService.register(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(movement, "Movimentação registrada com sucesso"));
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<ApiResponse<List<StockMovement>>> findByProduct(@PathVariable Long productId) {
        List<StockMovement> movements = movementService.findByProduct(productId);
        return ResponseEntity.ok(ApiResponse.success(movements, "Movimentações listadas com sucesso"));
    }
}