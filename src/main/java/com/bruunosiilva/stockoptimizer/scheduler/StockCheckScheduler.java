package com.bruunosiilva.stockoptimizer.scheduler;

import com.bruunosiilva.stockoptimizer.service.AlertService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@EnableScheduling
@RequiredArgsConstructor
@Slf4j
public class StockCheckScheduler {

    private final AlertService alertService;

    private static final int IDLE_DAYS = 30;

    @Scheduled(fixedRate = 3600000)
    public void checkStock() {
        log.info("Iniciando verificação automática de estoque...");

        alertService.checkLowStock();
        log.info("Verificação de estoque baixo concluída.");

        alertService.checkIdleStock(IDLE_DAYS);
        log.info("Verificação de estoque parado concluída. Critério: {} dias sem movimentação.", IDLE_DAYS);
    }
}