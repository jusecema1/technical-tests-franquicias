package com.jscm.ms.franquicia.domain.model;

import java.util.UUID;

public record ProductoMayorStockModel(UUID id, UUID sucursalId, String sucursalNombre, String nombre, int cantidad) {
}
