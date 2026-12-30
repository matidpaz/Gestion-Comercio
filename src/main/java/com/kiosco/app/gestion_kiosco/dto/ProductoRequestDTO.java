package com.kiosco.app.gestion_kiosco.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductoRequestDTO(
    
    @NotBlank(message = "El nombre del producto no puede estar vacío")
    String nombre,

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor que cero")
    double precio,
    
    @Min(value = 0, message = "El stocko no puede ser negativo")
    Integer stock
) 
{}