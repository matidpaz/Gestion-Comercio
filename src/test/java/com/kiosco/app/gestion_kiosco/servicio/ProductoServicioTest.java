package com.kiosco.app.gestion_kiosco.servicio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.kiosco.app.gestion_kiosco.entidades.Producto;
import com.kiosco.app.gestion_kiosco.repositorios.ProductoRepositorio;

@ExtendWith(MockitoExtension.class)
public class ProductoServicioTest {
    
    @Mock
    private ProductoRepositorio productoRepositorio;

    @InjectMocks
    private ProductoServicio productoServicio;

    @Test
    public void deberiaGuardarProductoValido() {
        
        // ARRANGE
    Producto producto = new Producto(
        "Mouse",
        new BigDecimal("100.00"),
        5
        );

        // Configuramos la respuesta del Mock
        when(productoRepositorio.save(producto))
            .thenReturn(producto);

        // ACT
        Producto devuelto = productoServicio.guardarProducto(producto);

        // ASSERT
        assertNotNull(devuelto);
        assertEquals("Mouse", devuelto.getNombre());

        verify(productoRepositorio).save(producto);
    }

    @Test
    public void deberiaBuscarProductoPorId() {

        // ARRANGE
        Long id = 1L;

        Producto producto = new Producto(
            "Mouse",
            new BigDecimal("100.00"),
            5
        );

        when(productoRepositorio.findById(id))
            .thenReturn(Optional.of(producto));

        // ACT
        Optional<Producto> encontrado =
            productoServicio.buscarProductoPorId(id);

        // ASSERT
        assertTrue(encontrado.isPresent());
        assertEquals("Mouse", encontrado.get().getNombre());

        verify(productoRepositorio).findById(id);
    }

    @Test
    public void deberiaListarProductos(){
        Producto producto1 = new Producto(
        "Mouse",
        new BigDecimal("100.00"),
        5
        );

        Producto producto2 = new Producto(
            "Teclado",
            new BigDecimal("200.00"),
            10
        );

        when(productoRepositorio.findAll())
            .thenReturn(List.of(producto1, producto2));

        List<Producto> resultado =
            productoServicio.listarProductos();

        assertEquals(2, resultado.size());

        verify(productoRepositorio).findAll();
    }

    @Test
    public void deberiaActualizarProducto(){
        Producto existente = new Producto(
        "Mouse",
        new BigDecimal("100.00"),
        5
        );

        Producto datosNuevos = new Producto(
            "Mouse Logitech",
            new BigDecimal("150.00"),
            10
        );

        when(productoRepositorio.findById(1L))
            .thenReturn(Optional.of(existente));

        when(productoRepositorio.save(existente))
            .thenReturn(existente);

        Producto actualizado =
            productoServicio.actualizarProducto(1L, datosNuevos);

        assertEquals("Mouse Logitech", actualizado.getNombre());

        assertEquals(
            0,
            new BigDecimal("150.00")
                .compareTo(actualizado.getPrecio())
        );

        assertEquals(10, actualizado.getStock());

        verify(productoRepositorio).findById(1L);
        verify(productoRepositorio).save(existente);
    }

    @Test
    public void deberiaEliminarProducto(){
        when(productoRepositorio.existsById(1L))
        .thenReturn(true);

        productoServicio.eliminarProducto(1L);

        verify(productoRepositorio).existsById(1L);
        verify(productoRepositorio).deleteById(1L);
    }
    

        

    
    
}
