package com.jscm.ms.franquicia.application.handler;

import com.jscm.ms.franquicia.application.dto.SucursalRequestDto;
import com.jscm.ms.franquicia.domain.model.SucursalModel;

public interface ISucursalHandler {

    SucursalModel addSucursal(SucursalRequestDto request);

}
