package com.kiosco.app.gestion_kiosco.entidades;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class ProductoTest {
    
    @Test
    void deberiaCrearProductoValido() {

        Producto producto = new Producto(
            "Mouse Logitech",
            new BigDecimal("15000.00"),
            10
        );

        assertEquals("Mouse Logitech", producto.getNombre());

        assertEquals(
            0,
            new BigDecimal("15000.00")
                .compareTo(producto.getPrecio())
        );

        assertEquals(10, producto.getStock());
    }

    @Test
    void deberiaRechazarNombreVacio() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Producto(
                "",
                new BigDecimal("15000.00"),
                10
            )
        );
    }

    @Test
    void deberiaRechazarPrecioNegativo() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Producto(
                "Mouse",
                new BigDecimal("-100.00"),
                10
            )
        );
    }

    @Test
    void deberiaRechazarPrecioCero() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Producto(
                "Mouse",
                BigDecimal.ZERO,
                10
            )
        );
    }

    @Test
    void deberiaRechazarStockNegativo() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Producto(
                "Mouse",
                new BigDecimal("15000.00"),
                -5
            )
        );
    }

    @Test
    void deberiaPermitirStockCero() {

        Producto producto = new Producto(
            "Mouse",
            new BigDecimal("15000.00"),
            0
        );

        assertEquals(0, producto.getStock());
    }
}
