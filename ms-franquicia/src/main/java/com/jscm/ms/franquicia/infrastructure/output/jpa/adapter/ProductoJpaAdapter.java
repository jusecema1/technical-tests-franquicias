package com.jscm.ms.franquicia.infrastructure.output.jpa.adapter;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import com.jscm.ms.franquicia.domain.model.ProductoMayorStockModel;
import com.jscm.ms.franquicia.domain.model.ProductoModel;
import com.jscm.ms.franquicia.domain.spi.IProductoPersistencePort;
import com.jscm.ms.franquicia.infrastructure.output.jpa.entity.ProductoEntity;
import com.jscm.ms.franquicia.infrastructure.output.jpa.mapper.IProductoJpaMapper;
import com.jscm.ms.franquicia.infrastructure.output.jpa.repository.IProductoRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ProductoJpaAdapter implements IProductoPersistencePort {

    private final IProductoRepository repository;
    private final IProductoJpaMapper mapper;

    @Override
    public void save(ProductoModel model) {
        ProductoEntity entity = mapper.toEntity(model);
        entity.setCreated_at(Instant.now());
        repository.save(entity);
    }

    @Override
    public List<ProductoModel> findAll() {
        return mapper.toModelList(repository.findAll());
    }

    @Override
    public List<ProductoMayorStockModel> findMayorStockByFranquiciaId(UUID franquiciaId) {
        return repository.findMayorStockByFranquiciaId(franquiciaId).stream()
                .map(product -> new ProductoMayorStockModel(
                        product.getId(),
                        product.getSucursalId(),
                        product.getSucursalNombre(),
                        product.getNombre(),
                        product.getCantidad()))
                .toList();
    }

    @Override
    public ProductoModel findById(UUID id) {
        return mapper.toModel(repository.findById(id).orElse(null));
    }

    @Override
    public void update(UUID id, ProductoModel model) {
        ProductoEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrada"));
        entity.setUpdated_at(Instant.now());
        if (model.nombre() != null)
            entity.setNombre(model.nombre());
        if (model.cantidad() != null)
            entity.setCantidad(model.cantidad());
        repository.save(entity);
    }

    @Override
    public void delete(UUID id) {
        repository.deleteById(id);
    }

}
