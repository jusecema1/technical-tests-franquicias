package com.jscm.ms.franquicia.domain.spi;

import java.util.List;
import java.util.UUID;

import com.jscm.ms.franquicia.domain.model.ProductoModel;
import com.jscm.ms.franquicia.domain.model.ProductoMayorStockModel;

public interface IProductoPersistencePort {

    void save(ProductoModel model);

    List<ProductoModel> findAll();
    ProductoModel findById(UUID id);

    void update(UUID id, ProductoModel model);

    void delete(UUID id);

    List<ProductoMayorStockModel> findMayorStockByFranquiciaId(UUID franquiciaId);


}
