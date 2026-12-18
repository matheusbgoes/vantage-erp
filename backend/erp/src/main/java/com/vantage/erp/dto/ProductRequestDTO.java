package com.vantage.erp.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

/**
 * DTO for creating or updating a product.
 * Used as input in API endpoints to avoid exposing the @Entity directly.
 */
public record ProductRequestDTO(
    @NotBlank(message = "O nome do produto não pode ser vazio")
    @Size(min = 2, max = 120, message = "O nome do produto deve ter entre 2 e 120 caracteres")
    String name,

    @NotNull(message = "A quantidade em estoque é obrigatória")
    @PositiveOrZero(message = "A quantidade em estoque não pode ser negativa")
    @Max(value = 1000000, message = "A quantidade em estoque não pode exceder 1.000.000")
    Integer stockQuantity,

    @NotNull(message = "O preço é obrigatório")
    @Positive(message = "O preço deve ser positivo")
    @DecimalMax(value = "10000000.00", message = "O preço não pode exceder 10.000.000,00")
    BigDecimal price,

    @NotNull(message = "O nível mínimo de estoque é obrigatório")
    @PositiveOrZero(message = "O nível mínimo de estoque não pode ser negativo")
    @Max(value = 1000000, message = "O nível mínimo de estoque não pode exceder 1.000.000")
    Integer minStockLevel
) {
}
