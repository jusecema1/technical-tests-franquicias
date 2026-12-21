package com.jscm.ms.franquicia.infrastructure.input.web.adapter;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jscm.ms.franquicia.application.dto.SucursalRequestDto;
import com.jscm.ms.franquicia.application.dto.SucursalResponseDto;
import com.jscm.ms.franquicia.application.handler.ISucursalHandler;
import com.jscm.ms.franquicia.application.mapper.ISucursalApplicationMapper;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("sucursal")
@RequiredArgsConstructor
public class SucursalWebController {

    private final ISucursalHandler handler;
    private final ISucursalApplicationMapper mapper;

    @Operation(summary = "Add a new")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Created", content = @Content),
            @ApiResponse(responseCode = "409", description = "Already exists", content = @Content)
    })
    @PostMapping("")
    public ResponseEntity<SucursalResponseDto> addSucursal(@Valid @RequestBody SucursalRequestDto request) {
        SucursalResponseDto response = mapper.toResponse(handler.addSucursal(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
