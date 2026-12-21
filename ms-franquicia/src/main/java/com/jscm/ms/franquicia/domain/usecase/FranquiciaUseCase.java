package com.jscm.ms.franquicia.domain.usecase;

import java.util.List;
import java.util.UUID;

import com.jscm.ms.franquicia.domain.api.IFranquiciaServicePort;
import com.jscm.ms.franquicia.domain.model.FranquiciaModel;
import com.jscm.ms.franquicia.domain.spi.IFranquiciaPersistencePort;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class FranquiciaUseCase implements IFranquiciaServicePort {

    private final IFranquiciaPersistencePort persistencePort;

    @Override
    public void saveFranquicia(FranquiciaModel model) {
        persistencePort.save(model);
    }

    @Override
    public List<FranquiciaModel> getFranquicias() {
        return persistencePort.findAll();
    }

    @Override
    public FranquiciaModel getFranquiciaById(UUID id) {
        return persistencePort.findById(id);
    }

    @Override
    public void updateFranquicia(UUID id, FranquiciaModel model) {
        persistencePort.update(id, model);
    }
}
