package com.jscm.ms.franquicia.application.dto;

import jakarta.validation.constraints.NotBlank;

public record FranquiciaUpdRequestDto(@NotBlank String nombre) {

}
