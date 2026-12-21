package com.jscm.ms.franquicia.domain.usecase;

import com.jscm.ms.franquicia.domain.api.ISucursalServicePort;
import com.jscm.ms.franquicia.domain.model.SucursalModel;
import com.jscm.ms.franquicia.domain.spi.ISucursalPersistencePort;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class SucursalUseCase implements ISucursalServicePort {
    private final ISucursalPersistencePort persistencePort;

    @Override
    public void saveSucursal(SucursalModel model) {
        persistencePort.save(model);
    }

}
