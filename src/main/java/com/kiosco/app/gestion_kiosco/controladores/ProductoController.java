package com.kiosco.app.gestion_kiosco.controladores;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kiosco.app.gestion_kiosco.dto.ProductoRequestDTO;
import com.kiosco.app.gestion_kiosco.dto.ProductoResponseDTO;
import com.kiosco.app.gestion_kiosco.entidades.Producto;
import com.kiosco.app.gestion_kiosco.mapper.ProductoMapper;
import com.kiosco.app.gestion_kiosco.servicio.ProductoServicio;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    
    private final ProductoServicio productoServicio;

    public ProductoController(ProductoServicio productoServicio){
        this.productoServicio = productoServicio;
    }

    @GetMapping
    public List<ProductoResponseDTO> listarProductos(){
        return productoServicio.listarProductos()
               .stream()
               .map(producto -> ProductoMapper.toResponseDTO(producto))
               .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> buscarProductoPorId(@PathVariable Long id){
        return productoServicio.buscarProductoPorId(id)
               .map(producto -> ProductoMapper.toResponseDTO(producto))
               .map(dto -> ResponseEntity.ok(dto))
               .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ProductoResponseDTO> crearProducto(@Valid @RequestBody ProductoRequestDTO dto){

        Producto producto = ProductoMapper.toEntity(dto);

        Producto guardado = productoServicio.guardarProducto(producto);

        ProductoResponseDTO respuesta = ProductoMapper.toResponseDTO(guardado);

        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> actualizarProducto(@PathVariable Long id, @Valid @RequestBody ProductoRequestDTO dto){

        Producto datosNuevos = ProductoMapper.toEntity(dto);

        Producto actualizado = productoServicio.actualizarProducto(id, datosNuevos);

        ProductoResponseDTO respuesta = ProductoMapper.toResponseDTO(actualizado);

        return ResponseEntity.ok(respuesta);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id){

        productoServicio.eliminarProducto(id);
        
        return ResponseEntity.noContent().build();
    }
    
}
