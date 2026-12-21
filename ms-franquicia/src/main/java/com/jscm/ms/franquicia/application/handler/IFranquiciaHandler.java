package com.jscm.ms.franquicia.application.handler;

import java.util.List;
import java.util.UUID;

import com.jscm.ms.franquicia.application.dto.FranquiciaAddRequestDto;
import com.jscm.ms.franquicia.application.dto.FranquiciaUpdRequestDto;
import com.jscm.ms.franquicia.domain.model.FranquiciaModel;

public interface IFranquiciaHandler {
    void addFranquicia(FranquiciaAddRequestDto request);

    List<FranquiciaModel> getFranquicias();

    FranquiciaModel getFranquiciaById(UUID id);

    void updateFranquicia(UUID id, FranquiciaUpdRequestDto request);
}
