package com.jscm.ms.fanquicia.infrastructure.output.jpa.adapter;

import com.jscm.ms.fanquicia.domain.model.FranquiciaModel;
import com.jscm.ms.fanquicia.domain.spi.IFranquiciaPersistencePort;
import com.jscm.ms.fanquicia.infrastructure.output.jpa.mapper.IFranquiciaMapper;
import com.jscm.ms.fanquicia.infrastructure.output.jpa.repository.IFranquiciaRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class FranquiciaJpaAdapter implements IFranquiciaPersistencePort{

    private IFranquiciaRepository repository;
    private IFranquiciaMapper mapper;

    @Override
    public void save(FranquiciaModel model) {
        repository.save(mapper.toEntity(model));
    }

}
