package com.bruunosiilva.stockoptimizer.repository;

import com.bruunosiilva.stockoptimizer.model.Alert;
import com.bruunosiilva.stockoptimizer.model.Alert.AlertStatus;
import com.bruunosiilva.stockoptimizer.model.Alert.AlertType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AlertRepository extends JpaRepository<Alert, Long> {

    List<Alert> findByStatus(AlertStatus status);

    List<Alert> findByProductId(Long productId);

    Optional<Alert> findByProductIdAndTypeAndStatus(Long productId, AlertType type, AlertStatus status);
}