package com.devsenior.producto_api.repository;

import com.devsenior.producto_api.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IProductoRepository extends JpaRepository<Producto, Long> {
}
