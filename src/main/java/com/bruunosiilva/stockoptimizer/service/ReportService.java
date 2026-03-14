package com.bruunosiilva.stockoptimizer.service;

import com.bruunosiilva.stockoptimizer.model.Product;
import com.bruunosiilva.stockoptimizer.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final ProductRepository productRepository;

    @Transactional(readOnly = true)
    public List<Map<String, Object>> getIdleStockReport(int days) {
        LocalDateTime since = LocalDateTime.now().minusDays(days);
        List<Product> products = productRepository.findIdleStockProducts(since);

        return products.stream().map(p -> {
            Map<String, Object> item = new HashMap<>();
            item.put("productId", p.getId());
            item.put("name", p.getName());
            item.put("sku", p.getSku());
            item.put("category", p.getCategory());
            item.put("quantity", p.getQuantity());
            item.put("unitPrice", p.getUnitPrice());
            item.put("totalValue", p.getUnitPrice().multiply(BigDecimal.valueOf(p.getQuantity())));
            item.put("idleSinceDays", days);
            return item;
        }).sorted((a, b) -> {
            BigDecimal va = (BigDecimal) a.get("totalValue");
            BigDecimal vb = (BigDecimal) b.get("totalValue");
            return vb.compareTo(va);
        }).toList();
    }

    @Transactional(readOnly = true)
    public List<Map<String, Object>> getLowStockReport() {
        List<Product> products = productRepository.findLowStockProducts();

        return products.stream().map(p -> {
            Map<String, Object> item = new HashMap<>();
            item.put("productId", p.getId());
            item.put("name", p.getName());
            item.put("sku", p.getSku());
            item.put("category", p.getCategory());
            item.put("quantity", p.getQuantity());
            item.put("minimumStock", p.getMinimumStock());
            item.put("deficit", p.getMinimumStock() - p.getQuantity());
            item.put("unitPrice", p.getUnitPrice());
            return item;
        }).toList();
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getSummary() {
        List<Product> all = productRepository.findAll();

        BigDecimal totalValue = all.stream()
                .map(p -> p.getUnitPrice().multiply(BigDecimal.valueOf(p.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long lowStockCount = productRepository.findLowStockProducts().size();

        LocalDateTime since30 = LocalDateTime.now().minusDays(30);
        long idleCount = productRepository.findIdleStockProducts(since30).size();

        BigDecimal idleValue = productRepository.findIdleStockProducts(since30).stream()
                .map(p -> p.getUnitPrice().multiply(BigDecimal.valueOf(p.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, Object> summary = new HashMap<>();
        summary.put("totalProducts", all.size());
        summary.put("totalStockValue", totalValue);
        summary.put("lowStockProducts", lowStockCount);
        summary.put("idleStockProducts", idleCount);
        summary.put("idleStockValue", idleValue);
        summary.put("idleStockPercentage",
                totalValue.compareTo(BigDecimal.ZERO) > 0
                        ? idleValue.multiply(BigDecimal.valueOf(100)).divide(totalValue, 2, java.math.RoundingMode.HALF_UP)
                        : BigDecimal.ZERO);
        return summary;
    }
}