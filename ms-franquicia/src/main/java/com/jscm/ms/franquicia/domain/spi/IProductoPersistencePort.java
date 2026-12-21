package com.jscm.ms.franquicia.domain.spi;

import java.util.List;
import java.util.UUID;

import com.jscm.ms.franquicia.domain.model.ProductoModel;

public interface IProductoPersistencePort {

    void save(ProductoModel model);

    List<ProductoModel> findAll();

    ProductoModel findById(UUID id);

    void update(UUID id, ProductoModel model);

    void delete(UUID id);

}
