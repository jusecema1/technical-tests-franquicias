package com.jscm.ms.franquicia.infrastructure.output.jpa.adapter;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import com.jscm.ms.franquicia.domain.model.SucursalModel;
import com.jscm.ms.franquicia.domain.spi.ISucursalPersistencePort;
import com.jscm.ms.franquicia.infrastructure.output.jpa.entity.SucursalEntity;
import com.jscm.ms.franquicia.infrastructure.output.jpa.mapper.ISucursalJpaMapper;
import com.jscm.ms.franquicia.infrastructure.output.jpa.repository.ISucursalRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class SucursalJpaAdapter implements ISucursalPersistencePort {

    private final ISucursalRepository repository;
    private final ISucursalJpaMapper mapper;

    @Override
    public void save(SucursalModel model) {
        SucursalEntity entity = mapper.toEntity(model);
        entity.setCreated_at(Instant.now());
        repository.save(entity);
    }

    @Override
    public List<SucursalModel> findAll() {
        return mapper.toModelList(repository.findAll());
    }

    @Override
    public SucursalModel findById(UUID id) {
        return mapper.toModel(repository.findById(id).orElse(null));
    }

    @Override
    public void update(SucursalModel model) {
        SucursalEntity entity = repository.findById(model.id()).orElseThrow(()->new RuntimeException("Sucursal no encontrada"));
        entity.setUpdated_at(Instant.now());
        entity.setNombre(model.nombre());
        repository.save(entity);
    }

}
