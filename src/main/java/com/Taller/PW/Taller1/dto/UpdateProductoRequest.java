package com.Taller.PW.Taller1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;


@Getter
@Setter
public class UpdateProductoRequest {
    @NotBlank(message = "name is required")
    @Size(max = 120, message = "name must be <= 120 chars")
    private String name;

    @Size(max = 2000, message = "description must be <= 2000 chars")
    private String description;

    @NotBlank(message = "price is required")
    private String price;

    @NotBlank(message = "stock is required")
    private String stock;

    private LocalDate dueDate;
}
