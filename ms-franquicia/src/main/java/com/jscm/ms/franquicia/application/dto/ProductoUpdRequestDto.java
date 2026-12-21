package com.jscm.ms.franquicia.application.dto;

import jakarta.validation.constraints.Min;

public record ProductoUpdRequestDto(String nombre, @Min(0) Integer cantidad) {

}
