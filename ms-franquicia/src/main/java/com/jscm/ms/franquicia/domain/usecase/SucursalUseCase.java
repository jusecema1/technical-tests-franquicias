package com.jscm.ms.franquicia.domain.usecase;

import java.util.List;
import java.util.UUID;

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

    @Override
    public List<SucursalModel> getSucursales() {
        return persistencePort.findAll();
    }

    @Override
    public SucursalModel getSucursalById(UUID id) {
        return persistencePort.findById(id);
    }

    @Override
    public void updateSucursal(SucursalModel model) {
        persistencePort.update(model);
    }

}
