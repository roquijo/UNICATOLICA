package com.devsenior.producto_api.service;

import com.devsenior.producto_api.model.Producto;
import com.devsenior.producto_api.model.ProductoDto;
import com.devsenior.producto_api.repository.IProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private IProductoRepository iProducto;

    public List<Producto> findAll() {
        return iProducto.findAll();
    }

    public Optional<Producto> findById(Long id) {
        return iProducto.findById(id);
    }

    public Producto save(Producto producto) {
        return iProducto.save(producto);
    }

    public Producto update(Long id, ProductoDto productoActualizado) {
        Optional<Producto> productoExistente = iProducto.findById(id);
        if (productoExistente.isPresent()) {
            Producto producto = productoExistente.get();
            producto.setNombre(productoActualizado.getNombre());
            producto.setPrecio(productoActualizado.getPrecio());
            producto.setCantidad(productoActualizado.getCantidad());
            producto.setStock(productoActualizado.getStock());
            return iProducto.save(producto);
        }
        return null;
    }

    public boolean delete(Long id) {
        if (iProducto.existsById(id)) {
            iProducto.deleteById(id);
            return true;
        }
        return false;
    }
}
