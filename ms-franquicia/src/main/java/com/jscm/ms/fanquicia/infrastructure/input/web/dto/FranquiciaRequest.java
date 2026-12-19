package com.jscm.ms.fanquicia.infrastructure.input.web.dto;

import java.util.UUID;

import jakarta.validation.constraints.NotBlank;

public record FranquiciaRequest(UUID id, @NotBlank String nombre) {

}
