package com.jscm.ms.franquicia.infrastructure.output.jpa.adapter;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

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
    public ProductoModel findById(UUID id) {
        return mapper.toModel(repository.findById(id).orElse(null));
    }

    @Override
    public void update(ProductoModel model) {
        ProductoEntity entity = repository.findById(model.id())
                .orElseThrow(() -> new RuntimeException("Producto no encontrada"));
        entity.setUpdated_at(Instant.now());
        entity.setNombre(model.nombre());
        repository.save(entity);
    }

}
