package com.jscm.ms.franquicia.infrastructure.output.jpa.adapter;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import com.jscm.ms.franquicia.domain.model.FranquiciaModel;
import com.jscm.ms.franquicia.domain.spi.IFranquiciaPersistencePort;
import com.jscm.ms.franquicia.infrastructure.output.jpa.entity.FranquiciaEntity;
import com.jscm.ms.franquicia.infrastructure.output.jpa.mapper.IFranquiciaJpaMapper;
import com.jscm.ms.franquicia.infrastructure.output.jpa.repository.IFranquiciaRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class FranquiciaJpaAdapter implements IFranquiciaPersistencePort {

    private final IFranquiciaRepository repository;
    private final IFranquiciaJpaMapper mapper;

    @Override
    public void save(FranquiciaModel model) {
        FranquiciaEntity entity = mapper.toEntity(model);
        entity.setCreated_at(Instant.now());
        repository.save(entity);
    }

    @Override
    public List<FranquiciaModel> findAll() {
        return mapper.toModelList(repository.findAll());
    }

    @Override
    public FranquiciaModel findById(UUID id) {
        return mapper.toModel(repository.findById(id).orElse(null));
    }

    @Override
    public void update(UUID id, FranquiciaModel model) {
        FranquiciaEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Franquicia no encontrada"));
        entity.setNombre(model.nombre());
        entity.setUpdated_at(Instant.now());
        repository.save(entity);
    }

}
