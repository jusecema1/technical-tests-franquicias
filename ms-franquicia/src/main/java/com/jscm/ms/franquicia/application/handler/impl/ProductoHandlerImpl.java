package com.jscm.ms.franquicia.application.handler.impl;

import java.util.List;
import java.util.UUID;

import com.jscm.ms.franquicia.application.dto.ProductoAddRequestDto;
import com.jscm.ms.franquicia.application.dto.ProductoUpdRequestDto;
import com.jscm.ms.franquicia.application.handler.IProductoHandler;
import com.jscm.ms.franquicia.application.mapper.IProductoApplicationMapper;
import com.jscm.ms.franquicia.domain.api.IProductoServicePort;
import com.jscm.ms.franquicia.domain.model.ProductoMayorStockModel;
import com.jscm.ms.franquicia.domain.model.ProductoModel;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ProductoHandlerImpl implements IProductoHandler {

    private final IProductoServicePort servicePort;
    private final IProductoApplicationMapper mapper;

    @Override
    public void addProducto(ProductoAddRequestDto request) {
        servicePort.saveProducto(mapper.toModel(request));
    }

    @Override
    public List<ProductoModel> getProductos() {
        return servicePort.getProductos();
    }

    @Override
    public List<ProductoMayorStockModel> getMayorStockByFranquicia(UUID franquiciaId) {
        return servicePort.getMayorStockByFranquicia(franquiciaId);
    }

    @Override
    public ProductoModel getProductoById(UUID id) {
        return servicePort.getProductoById(id);
    }

    @Override
    public void updateProducto(UUID id, ProductoUpdRequestDto request) {
        servicePort.updateProducto(id, mapper.toModel(request));
    }

    @Override
    public void deleteProducto(UUID id) {
        servicePort.deleteProducto(id);
    }

}
