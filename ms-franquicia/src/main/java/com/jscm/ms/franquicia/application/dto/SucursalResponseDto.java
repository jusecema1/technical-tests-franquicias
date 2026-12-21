package com.jscm.ms.franquicia.application.dto;

import java.util.UUID;

public record SucursalResponseDto(UUID id, UUID franquiciaId, String nombre) {

}
