package com.jscm.ms.franquicia.application.handler;

import java.util.List;
import java.util.UUID;

import com.jscm.ms.franquicia.application.dto.ProductoAddRequestDto;
import com.jscm.ms.franquicia.application.dto.ProductoUpdRequestDto;
import com.jscm.ms.franquicia.domain.model.ProductoModel;

public interface IProductoHandler {

    void addProducto(ProductoAddRequestDto request);

    List<ProductoModel> getProductos();

    ProductoModel getProductoById(UUID id);

    void updateProducto(UUID id, ProductoUpdRequestDto request);

    void deleteProducto(UUID id);

}
