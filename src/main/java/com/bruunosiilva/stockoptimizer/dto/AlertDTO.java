package com.bruunosiilva.stockoptimizer.dto;

import com.bruunosiilva.stockoptimizer.model.Alert.AlertStatus;
import com.bruunosiilva.stockoptimizer.model.Alert.AlertType;
import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class AlertDTO {

    private Long id;
    private Long productId;
    private String productName;
    private AlertType type;
    private AlertStatus status;
    private String message;
    private LocalDateTime createdAt;
    private LocalDateTime resolvedAt;
}