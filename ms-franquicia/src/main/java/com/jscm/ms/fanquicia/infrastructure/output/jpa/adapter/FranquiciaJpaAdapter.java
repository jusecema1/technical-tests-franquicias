package com.jscm.ms.fanquicia.infrastructure.output.jpa.adapter;

import java.time.Instant;

import com.jscm.ms.fanquicia.domain.model.FranquiciaModel;
import com.jscm.ms.fanquicia.domain.spi.IFranquiciaPersistencePort;
import com.jscm.ms.fanquicia.infrastructure.output.jpa.entity.FranquiciaEntity;
import com.jscm.ms.fanquicia.infrastructure.output.jpa.mapper.IFranquiciaJpaMapper;
import com.jscm.ms.fanquicia.infrastructure.output.jpa.repository.IFranquiciaRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class FranquiciaJpaAdapter implements IFranquiciaPersistencePort{

    private final IFranquiciaRepository repository;
    private final IFranquiciaJpaMapper mapper;

    @Override
    public void save(FranquiciaModel model) {
        FranquiciaEntity entity = mapper.toEntity(model);
        entity.setCreated_at(Instant.now());
        repository.save(entity);
    }

}
