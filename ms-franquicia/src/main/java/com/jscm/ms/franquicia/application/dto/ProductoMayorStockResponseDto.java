package com.jscm.ms.franquicia.application.dto;

import java.util.UUID;

public record ProductoMayorStockResponseDto(UUID id, UUID sucursalId, String sucursalNombre, String nombre, int cantidad) {
}
