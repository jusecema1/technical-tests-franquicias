package com.jscm.ms.franquicia.application.handler;

import java.util.List;
import java.util.UUID;

import com.jscm.ms.franquicia.application.dto.FranquiciaRequestDto;
import com.jscm.ms.franquicia.domain.model.FranquiciaModel;

import jakarta.validation.Valid;

public interface IFranquiciaHandler {
    void addFranquicia(FranquiciaRequestDto request);

    List<FranquiciaModel> getFranquicias();

    FranquiciaModel getFranquiciaById(UUID id);

    void updateFranquicia(FranquiciaRequestDto request);
}
