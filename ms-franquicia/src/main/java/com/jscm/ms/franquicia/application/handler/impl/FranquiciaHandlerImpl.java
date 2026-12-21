package com.jscm.ms.franquicia.application.handler.impl;

import java.util.List;
import java.util.UUID;

import com.jscm.ms.franquicia.application.dto.FranquiciaAddRequestDto;
import com.jscm.ms.franquicia.application.dto.FranquiciaUpdRequestDto;
import com.jscm.ms.franquicia.application.handler.IFranquiciaHandler;
import com.jscm.ms.franquicia.application.mapper.IFranquiciaApplicationMapper;
import com.jscm.ms.franquicia.domain.api.IFranquiciaServicePort;
import com.jscm.ms.franquicia.domain.model.FranquiciaModel;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class FranquiciaHandlerImpl implements IFranquiciaHandler {

    private final IFranquiciaServicePort servicePort;
    private final IFranquiciaApplicationMapper mapper;

    @Override
    public void addFranquicia(FranquiciaAddRequestDto request) {
        servicePort.saveFranquicia(mapper.toModel(request));
    }

    @Override
    public List<FranquiciaModel> getFranquicias() {
        return servicePort.getFranquicias();
    }

    @Override
    public FranquiciaModel getFranquiciaById(UUID id) {
        return servicePort.getFranquiciaById(id);
    }

    @Override
    public void updateFranquicia(UUID id, FranquiciaUpdRequestDto request) {
        servicePort.updateFranquicia(id, mapper.toModel(request));
    }

}
