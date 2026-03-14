package com.bruunosiilva.stockoptimizer.service;

import com.bruunosiilva.stockoptimizer.dto.AlertDTO;
import com.bruunosiilva.stockoptimizer.model.Alert;
import com.bruunosiilva.stockoptimizer.model.Alert.AlertStatus;
import com.bruunosiilva.stockoptimizer.model.Alert.AlertType;
import com.bruunosiilva.stockoptimizer.model.Product;
import com.bruunosiilva.stockoptimizer.repository.AlertRepository;
import com.bruunosiilva.stockoptimizer.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AlertService {

    private final AlertRepository alertRepository;
    private final ProductRepository productRepository;

    @Transactional
    public void checkLowStock() {
        List<Product> products = productRepository.findLowStockProducts();

        for (Product product : products) {
            Optional<Alert> existing = alertRepository
                    .findByProductIdAndTypeAndStatus(product.getId(), AlertType.LOW_STOCK, AlertStatus.ACTIVE);

            if (existing.isEmpty()) {
                Alert alert = Alert.builder()
                        .product(product)
                        .type(AlertType.LOW_STOCK)
                        .message("Estoque baixo: " + product.getName() +
                                " — quantidade atual: " + product.getQuantity() +
                                ", mínimo: " + product.getMinimumStock())
                        .build();
                alertRepository.save(alert);
            }
        }

        // Auto-resolve alertas LOW_STOCK cujo estoque foi normalizado
        List<Alert> activeAlerts = alertRepository.findByStatus(AlertStatus.ACTIVE);
        for (Alert alert : activeAlerts) {
            if (alert.getType() == AlertType.LOW_STOCK) {
                Product p = productRepository.findById(alert.getProduct().getId()).orElse(null);
                if (p != null && p.getQuantity() > p.getMinimumStock()) {
                    alert.setStatus(AlertStatus.RESOLVED);
                    alert.setResolvedAt(LocalDateTime.now());
                    alertRepository.save(alert);
                }
            }
        }
    }

    @Transactional
    public void checkIdleStock(int idleDays) {
        LocalDateTime since = LocalDateTime.now().minusDays(idleDays);
        List<Product> products = productRepository.findIdleStockProducts(since);

        for (Product product : products) {
            Optional<Alert> existing = alertRepository
                    .findByProductIdAndTypeAndStatus(product.getId(), AlertType.IDLE_STOCK, AlertStatus.ACTIVE);

            if (existing.isEmpty()) {
                Alert alert = Alert.builder()
                        .product(product)
                        .type(AlertType.IDLE_STOCK)
                        .message("Produto parado há mais de " + idleDays + " dias: " + product.getName())
                        .build();
                alertRepository.save(alert);
            }
        }
    }

    @Transactional(readOnly = true)
    public List<AlertDTO> findActiveAlerts() {
        return alertRepository.findByStatus(AlertStatus.ACTIVE)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<AlertDTO> findByProduct(Long productId) {
        return alertRepository.findByProductId(productId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public void resolveAlert(Long alertId) {
        Alert alert = alertRepository.findById(alertId)
                .orElseThrow(() -> new RuntimeException("Alerta não encontrado: " + alertId));
        alert.setStatus(AlertStatus.RESOLVED);
        alert.setResolvedAt(LocalDateTime.now());
        alertRepository.save(alert);
    }

    private AlertDTO toDTO(Alert alert) {
        return AlertDTO.builder()
                .id(alert.getId())
                .productId(alert.getProduct().getId())
                .productName(alert.getProduct().getName())
                .type(alert.getType())
                .status(alert.getStatus())
                .message(alert.getMessage())
                .createdAt(alert.getCreatedAt())
                .resolvedAt(alert.getResolvedAt())
                .build();
    }
}