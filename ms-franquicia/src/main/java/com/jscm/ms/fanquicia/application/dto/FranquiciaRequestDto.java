package com.jscm.ms.fanquicia.application.dto;

import jakarta.validation.constraints.NotBlank;

public record FranquiciaRequestDto(
        @NotBlank String nombre) {

}
