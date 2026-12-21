package com.jscm.ms.franquicia.domain.spi;

import com.jscm.ms.franquicia.domain.model.SucursalModel;

public interface ISucursalPersistencePort {
    void save(SucursalModel model);
}
