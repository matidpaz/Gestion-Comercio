package com.kiosco.app.gestion_kiosco.repositorio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.kiosco.app.gestion_kiosco.entidades.Producto;
import com.kiosco.app.gestion_kiosco.repositorios.ProductoRepositorio;

import java.util.Optional;

import java.util.List;

@SpringBootTest
@Transactional
public class ProductoRepositorioTest {
    
    @Autowired
    private ProductoRepositorio repository;

    @Test
    void deberiaGuardarProducto() {

        // ARRANGE: preparar los datos
        Producto producto = new Producto(
            "Mouse Logitech",
            new BigDecimal("15000.00"),
            5
        );

        // ACT: ejecutar la operación
        Producto guardado = repository.saveAndFlush(producto);

        // ASSERT: comprobar el resultado
        assertNotNull(guardado.getId());

        assertEquals("Mouse Logitech", guardado.getNombre());

        assertEquals(0, new BigDecimal("15000.00")
            .compareTo(guardado.getPrecio()));
    }

    @Test
    void deberiaBuscarProductoPorId() {
        // ARRANGE
        Producto producto = new Producto(
            "Monitor Samsung",
            new BigDecimal("150000.00"),
            5
        );

        Producto guardado = repository.saveAndFlush(producto);

        // ACT
        Optional<Producto> encontrado =
            repository.findById(guardado.getId());

        // ASSERT
        assertTrue(encontrado.isPresent());

        assertEquals(
            "Monitor Samsung",
            encontrado.get().getNombre()
        );
    }

    @Test
    void deberiaActualizarProducto() {
        // ARRANGE
        Producto producto = new Producto(
            "Mouse Logitech",
            new BigDecimal("15000.00"),
            10
        );

        Producto guardado = repository.saveAndFlush(producto);

        // ACT
        guardado.setPrecio(new BigDecimal("20000.00"));

        repository.saveAndFlush(guardado);

        // ASSERT
        Producto actualizado = repository
            .findById(guardado.getId())
            .orElseThrow();

        assertEquals(
            0,
            new BigDecimal("20000.00")
                .compareTo(actualizado.getPrecio())
        );
    }

    @Test
    void deberiaEliminarProducto() {
        // ARRANGE
        Producto producto = new Producto(
            "Teclado Redragon",
            new BigDecimal("45000.00"),
            3
        );

        Producto guardado = repository.saveAndFlush(producto);

        Long idProducto = guardado.getId();

        // ACT
        repository.deleteById(idProducto);
        repository.flush();

        // ASSERT
        boolean existe = repository.existsById(idProducto);

        assertFalse(existe);
    }

    @Test
    void deberiaListarProductos() {

        // ARRANGE: crear dos productos
        Producto producto1 = new Producto(
            "Teclado Logitech",
            new BigDecimal("25000.00"),
            10
        );

        Producto producto2 = new Producto(
            "Mouse Logitech",
            new BigDecimal("15000.00"),
            5
        );

        repository.saveAndFlush(producto1);
        repository.saveAndFlush(producto2);

        // ACT: recuperar todos los productos
        List<Producto> productos = repository.findAll();

        // ASSERT: comprobar los resultados
        assertTrue(productos.stream()
            .anyMatch(p -> p.getId().equals(producto1.getId())));

        assertTrue(productos.stream()
            .anyMatch(p -> p.getId().equals(producto2.getId())));
    }
}
