package com.bruunosiilva.stockoptimizer.repository;

import com.bruunosiilva.stockoptimizer.model.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {

    List<StockMovement> findByProductId(Long productId);

    List<StockMovement> findByProductIdAndCreatedAtAfter(Long productId, LocalDateTime since);
}