package com.jscm.ms.franquicia.application.handler.impl;

import com.jscm.ms.franquicia.application.dto.SucursalRequestDto;
import com.jscm.ms.franquicia.application.handler.ISucursalHandler;
import com.jscm.ms.franquicia.application.mapper.ISucursalApplicationMapper;
import com.jscm.ms.franquicia.domain.api.ISucursalServicePort;
import com.jscm.ms.franquicia.domain.model.SucursalModel;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class SucursalHandlerImpl implements ISucursalHandler{

    private final ISucursalServicePort servicePort;
    private final ISucursalApplicationMapper mapper;

    @Override
    public SucursalModel addSucursal(SucursalRequestDto request) {
        SucursalModel model = mapper.toModel(request);
        servicePort.saveSucursal(model);
        return model;
    }

}
