package com.jscm.ms.franquicia.domain.spi;

import java.util.List;
import java.util.UUID;

import com.jscm.ms.franquicia.domain.model.SucursalModel;

public interface ISucursalPersistencePort {
    void save(SucursalModel model);

    List<SucursalModel> findAll();

    SucursalModel findById(UUID id);

    void update(SucursalModel model);
}
