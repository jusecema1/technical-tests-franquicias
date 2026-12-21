package com.jscm.ms.franquicia.domain.model;

import java.util.UUID;

public record SucursalModel(UUID id, UUID franquiciaId, String nombre) {

}
