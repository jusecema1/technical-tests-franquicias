package com.jscm.ms.franquicia.domain.usecase;

import java.util.List;
import java.util.UUID;

import com.jscm.ms.franquicia.domain.api.IProductoServicePort;
import com.jscm.ms.franquicia.domain.model.ProductoModel;
import com.jscm.ms.franquicia.domain.model.ProductoMayorStockModel;
import com.jscm.ms.franquicia.domain.spi.IProductoPersistencePort;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ProductoUseCase implements IProductoServicePort {
    private final IProductoPersistencePort persistencePort;

    @Override
    public void saveProducto(ProductoModel model) {
        persistencePort.save(model);
    }

    @Override
    public List<ProductoModel> getProductos() {
        return persistencePort.findAll();
    }

    @Override
    public ProductoModel getProductoById(UUID id) {
        return persistencePort.findById(id);
    }

    @Override
    public void updateProducto(UUID id, ProductoModel model) {
        persistencePort.update(id, model);
    }

    @Override
    public void deleteProducto(UUID id) {
        persistencePort.delete(id);
    }

    @Override
    public List<ProductoMayorStockModel> getMayorStockByFranquicia(UUID franquiciaId) {
        return persistencePort.findMayorStockByFranquiciaId(franquiciaId);
    }
}
