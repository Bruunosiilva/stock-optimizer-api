package com.bruunosiilva.stockoptimizer.repository;

import com.bruunosiilva.stockoptimizer.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    boolean existsBySku(String sku);

    List<Product> findByCategory(String category);

    @Query("SELECT p FROM Product p WHERE p.quantity <= p.minimumStock")
    List<Product> findLowStockProducts();

    @Query("""
        SELECT p FROM Product p
        WHERE p.id NOT IN (
            SELECT DISTINCT sm.product.id FROM StockMovement sm
            WHERE sm.createdAt >= :since
        )
    """)
    List<Product> findIdleStockProducts(@Param("since") java.time.LocalDateTime since);
}