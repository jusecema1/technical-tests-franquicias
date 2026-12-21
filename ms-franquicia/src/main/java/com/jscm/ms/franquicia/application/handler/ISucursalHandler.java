package com.jscm.ms.franquicia.application.handler;

import java.util.List;
import java.util.UUID;

import com.jscm.ms.franquicia.application.dto.SucursalRequestDto;
import com.jscm.ms.franquicia.domain.model.SucursalModel;

public interface ISucursalHandler {

    void addSucursal(SucursalRequestDto request);

    List<SucursalModel> getSucursales();

    SucursalModel getSucursalById(UUID id);

    void updateSucursal(SucursalRequestDto request);

}
