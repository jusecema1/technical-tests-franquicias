package com.jscm.ms.fanquicia.domain.spi;

import com.jscm.ms.fanquicia.domain.model.FranquiciaModel;

public interface IFranquiciaPersistencePort {
    void save(FranquiciaModel model);
}
