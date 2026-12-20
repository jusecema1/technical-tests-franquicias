package com.jscm.ms.fanquicia.domain.usecase;

import com.jscm.ms.fanquicia.domain.api.IFranquiciaServicePort;
import com.jscm.ms.fanquicia.domain.model.FranquiciaModel;
import com.jscm.ms.fanquicia.domain.spi.IFranquiciaPersistencePort;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class FranquiciaUseCase implements IFranquiciaServicePort {

    private final IFranquiciaPersistencePort persistencePort;

    @Override
    public void saveFranquicia(FranquiciaModel model) {
        persistencePort.save(model);
    }
}
