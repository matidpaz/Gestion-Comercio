package com.kiosco.app.gestion_kiosco.servicio;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kiosco.app.gestion_kiosco.entidades.Producto;
import com.kiosco.app.gestion_kiosco.repositorios.ProductoRepositorio;

@Service
@Transactional
public class ProductoServicio {
    
    private final ProductoRepositorio productoRepositorio;  

    public ProductoServicio(ProductoRepositorio productoRepositorio) {
        this.productoRepositorio = productoRepositorio;
    }

    public Producto guardarProducto(Producto producto) {

        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo");
        }
        if (producto.getNombre() == null || producto.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio");
        }
        if (producto.getPrecio() == null || producto.getPrecio().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio del producto es obligatorio y debe ser mayor que cero");
        }
        if (producto.getStock() == null || producto.getStock() < 0) {
            throw new IllegalArgumentException("El stock del producto es obligatorio y no puede ser negativo");
        }
        return productoRepositorio.save(producto);
    }

    public Optional<Producto> buscarProductoPorId(Long id) {
        return productoRepositorio.findById(id);
    }

    public List<Producto> listarProductos() {
        return productoRepositorio.findAll();
    }

    @Transactional
    public Producto actualizarProducto(Long id, Producto nuevo) {
        Producto viejo = productoRepositorio.findById(id) // Verifica que el producto exista antes de actualizar
            .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));
        if (nuevo == null) {
            throw new IllegalStateException("Los datos son obligatorios");
        }
        viejo.setNombre(nuevo.getNombre());
        viejo.setPrecio(nuevo.getPrecio());
        viejo.setStock(nuevo.getStock());
        return productoRepositorio.save(viejo);
    }

    @Transactional
    public void eliminarProducto(Long id){
        if (!productoRepositorio.existsById(id)) {
            throw new IllegalStateException("El producto no se puede eliminar porque no existe");
        }
        productoRepositorio.deleteById(id);
    }
} 
