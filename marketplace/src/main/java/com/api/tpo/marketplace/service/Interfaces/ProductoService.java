package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import com.api.tpo.marketplace.entity.Producto;

public interface ProductoService {
    Producto createProducto(Producto producto);

    Producto getProductoById(Long id);

    List<Producto> getAllProductos();

    Producto updateProducto(Long id, Producto producto);

    void deleteProducto(Long id);
}
