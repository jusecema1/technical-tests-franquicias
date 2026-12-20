package com.jscm.ms.fanquicia.application.handler.impl;

import com.jscm.ms.fanquicia.application.dto.FranquiciaRequestDto;
import com.jscm.ms.fanquicia.application.handler.IFranquiciaHandler;
import com.jscm.ms.fanquicia.application.mapper.IFranquiciaApplicationMapper;
import com.jscm.ms.fanquicia.domain.api.IFranquiciaServicePort;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class FranquiciaHandler implements IFranquiciaHandler {

    private final IFranquiciaServicePort servicePort;
    private final IFranquiciaApplicationMapper mapper;

    @Override
    public void addFranquicia(FranquiciaRequestDto request) {
        servicePort.saveFranquicia(mapper.toModel(request));
    }

}
