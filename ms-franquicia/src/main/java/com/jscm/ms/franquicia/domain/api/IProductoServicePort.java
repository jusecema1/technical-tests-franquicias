package com.jscm.ms.franquicia.domain.api;

import java.util.List;
import java.util.UUID;

import com.jscm.ms.franquicia.domain.model.ProductoModel;

public interface IProductoServicePort {

    void saveProducto(ProductoModel model);

    List<ProductoModel> getProductos();

    ProductoModel getProductoById(UUID id);

    void updateProducto(UUID id, ProductoModel model);

    void deleteProducto(UUID id);

}
