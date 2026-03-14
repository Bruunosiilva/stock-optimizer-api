package com.bruunosiilva.stockoptimizer.dto;

import com.bruunosiilva.stockoptimizer.model.StockMovement.MovementType;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class MovementDTO {

    @NotNull(message = "ID do produto é obrigatório")
    private Long productId;

    @NotNull(message = "Tipo de movimentação é obrigatório")
    private MovementType type;

    @NotNull(message = "Quantidade é obrigatória")
    @Min(value = 1, message = "Quantidade deve ser maior que zero")
    private Integer quantity;

    private String reason;
}