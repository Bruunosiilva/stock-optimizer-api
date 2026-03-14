package com.bruunosiilva.stockoptimizer.controller;

import com.bruunosiilva.stockoptimizer.dto.AlertDTO;
import com.bruunosiilva.stockoptimizer.dto.ApiResponse;
import com.bruunosiilva.stockoptimizer.service.AlertService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
@RequiredArgsConstructor
public class AlertController {

    private final AlertService alertService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<AlertDTO>>> findActive() {
        List<AlertDTO> alerts = alertService.findActiveAlerts();
        return ResponseEntity.ok(ApiResponse.success(alerts, "Alertas ativos listados com sucesso"));
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<ApiResponse<List<AlertDTO>>> findByProduct(@PathVariable Long productId) {
        List<AlertDTO> alerts = alertService.findByProduct(productId);
        return ResponseEntity.ok(ApiResponse.success(alerts, "Alertas do produto listados com sucesso"));
    }

    @PatchMapping("/{id}/resolve")
    public ResponseEntity<ApiResponse<Void>> resolve(@PathVariable Long id) {
        alertService.resolveAlert(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Alerta resolvido com sucesso"));
    }

    @PostMapping("/check")
    public ResponseEntity<ApiResponse<Void>> triggerCheck() {
        alertService.checkLowStock();
        alertService.checkIdleStock(30);
        return ResponseEntity.ok(ApiResponse.success(null, "Verificação executada com sucesso"));
    }
}