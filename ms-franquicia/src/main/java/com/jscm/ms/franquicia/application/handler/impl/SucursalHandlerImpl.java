package com.jscm.ms.franquicia.application.handler.impl;

import java.util.List;
import java.util.UUID;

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
    public void addSucursal(SucursalRequestDto request) {
        servicePort.saveSucursal(mapper.toModel(request));
    }

    @Override
    public List<SucursalModel> getSucursales() {
        return servicePort.getSucursales();
    }

    @Override
    public SucursalModel getSucursalById(UUID id) {
        return servicePort.getSucursalById(id);
    }

    @Override
    public void updateSucursal(SucursalRequestDto request) {
        servicePort.updateSucursal(mapper.toModel(request));
    }

}
