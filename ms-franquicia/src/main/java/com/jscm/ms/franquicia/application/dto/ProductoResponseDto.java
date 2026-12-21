package com.jscm.ms.franquicia.application.dto;

import java.util.UUID;

public record ProductoResponseDto(UUID id, UUID sucursalId, String nombre, int cantidad) {

}
