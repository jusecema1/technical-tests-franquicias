package com.jscm.ms.franquicia.application.handler;

import java.util.List;
import java.util.UUID;

import com.jscm.ms.franquicia.application.dto.ProductoRequestDto;
import com.jscm.ms.franquicia.domain.model.ProductoModel;

public interface IProductoHandler {

    void addProducto(ProductoRequestDto request);

    List<ProductoModel> getProductos();

    ProductoModel getProductoById(UUID id);

    void updateProducto(ProductoRequestDto request);

}
