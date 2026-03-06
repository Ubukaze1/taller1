package com.Taller.PW.Taller1.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateProductoRequest {
    @NotBlank(message = "name is required")
    @Size(max = 120, message = "name must be <= 120 chars")
    private String name;

    @Size(max = 2000, message = "description must be <= 2000 chars")
    private String description;

    @PositiveOrZero
    @NotNull(message = "Not null")
    private BigDecimal price;

    @PositiveOrZero
    @NotNull(message = "Not null")
    private Integer stock;

    private LocalDate dueDate;

}