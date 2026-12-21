package com.jscm.ms.franquicia.application.dto;

import java.util.UUID;

import jakarta.validation.constraints.NotBlank;

public record SucursalRequestDto(@NotBlank UUID franquiciaId, @NotBlank String nombre) {

}
