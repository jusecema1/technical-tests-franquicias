package com.jscm.ms.franquicia.domain.api;

import java.util.List;
import java.util.UUID;

import com.jscm.ms.franquicia.domain.model.FranquiciaModel;

public interface IFranquiciaServicePort {
    void saveFranquicia(FranquiciaModel model);

    List<FranquiciaModel> getFranquicias();

    FranquiciaModel getFranquiciaById(UUID id);

    void updateFranquicia(UUID id, FranquiciaModel model);
}
