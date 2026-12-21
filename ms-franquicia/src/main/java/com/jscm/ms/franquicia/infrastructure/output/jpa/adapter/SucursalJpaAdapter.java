package com.jscm.ms.franquicia.infrastructure.output.jpa.adapter;

import java.time.Instant;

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

}
