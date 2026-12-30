package com.kiosco.app.gestion_kiosco.mapper;

import java.math.BigDecimal;

import com.kiosco.app.gestion_kiosco.dto.ProductoRequestDTO;
import com.kiosco.app.gestion_kiosco.dto.ProductoResponseDTO;
import com.kiosco.app.gestion_kiosco.entidades.Producto;

public class ProductoMapper {
    
    private ProductoMapper() {
        // Constructor privado para evitar instanciación
    }

     // Convierte un RequestDTO en una entidad Producto
    public static Producto toEntity(ProductoRequestDTO dto) {

        return new Producto(
            dto.nombre(),
            BigDecimal.valueOf(dto.precio()),
            dto.stock()
        );
    }

    // Convierte una entidad Producto en un ResponseDTO
    public static ProductoResponseDTO toResponseDTO(Producto producto) {

        return new ProductoResponseDTO(
            producto.getId(),
            producto.getNombre(),
            producto.getPrecio(),
            producto.getStock()
        );
    }
}
