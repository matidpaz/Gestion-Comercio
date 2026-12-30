package com.kiosco.app.gestion_kiosco.dto;

import java.math.BigDecimal;

public record ProductoResponseDTO(

    Long id,
    String nombre,
    BigDecimal precio,
    Integer stock
) 
{}
