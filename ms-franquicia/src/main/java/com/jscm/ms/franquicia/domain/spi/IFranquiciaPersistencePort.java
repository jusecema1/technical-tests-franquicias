package com.jscm.ms.franquicia.domain.spi;

import java.util.List;
import java.util.UUID;

import com.jscm.ms.franquicia.domain.model.FranquiciaModel;

public interface IFranquiciaPersistencePort {
    void save(FranquiciaModel model);

    List<FranquiciaModel> findAll();

    FranquiciaModel findById(UUID id);

    void update(UUID id, FranquiciaModel model);
}
