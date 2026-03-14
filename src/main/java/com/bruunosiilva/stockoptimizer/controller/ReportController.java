package com.bruunosiilva.stockoptimizer.controller;

import com.bruunosiilva.stockoptimizer.dto.ApiResponse;
import com.bruunosiilva.stockoptimizer.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/idle-stock")
    public ResponseEntity<ApiResponse<Object>> idleStockReport(
            @RequestParam(defaultValue = "30") int days) {
        return ResponseEntity.ok(ApiResponse.success(
                reportService.getIdleStockReport(days),
                "Relatório de estoque parado gerado com sucesso"));
    }

    @GetMapping("/low-stock")
    public ResponseEntity<ApiResponse<Object>> lowStockReport() {
        return ResponseEntity.ok(ApiResponse.success(
                reportService.getLowStockReport(),
                "Relatório de estoque baixo gerado com sucesso"));
    }

    @GetMapping("/summary")
    public ResponseEntity<ApiResponse<Map<String, Object>>> summary() {
        return ResponseEntity.ok(ApiResponse.success(
                reportService.getSummary(),
                "Resumo do estoque gerado com sucesso"));
    }
}