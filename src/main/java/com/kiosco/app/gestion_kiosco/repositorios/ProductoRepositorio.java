package com.kiosco.app.gestion_kiosco.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kiosco.app.gestion_kiosco.entidades.Producto;

public interface ProductoRepositorio extends JpaRepository<Producto, Long> {
    
}
