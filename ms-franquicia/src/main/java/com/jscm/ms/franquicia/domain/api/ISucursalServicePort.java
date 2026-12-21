package com.jscm.ms.franquicia.domain.api;

import java.util.List;
import java.util.UUID;

import com.jscm.ms.franquicia.domain.model.SucursalModel;

public interface ISucursalServicePort {
    void saveSucursal(SucursalModel model);

    List<SucursalModel> getSucursales();

    SucursalModel getSucursalById(UUID id);

    void updateSucursal(SucursalModel model);
}
