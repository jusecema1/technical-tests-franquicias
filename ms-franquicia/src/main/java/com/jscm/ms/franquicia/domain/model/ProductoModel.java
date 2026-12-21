package com.jscm.ms.franquicia.domain.model;

import java.util.UUID;

public record ProductoModel(UUID id, UUID sucursalId, String nombre, Integer cantidad) {

}
