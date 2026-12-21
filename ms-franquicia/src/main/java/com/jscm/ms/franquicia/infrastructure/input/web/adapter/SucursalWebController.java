package com.jscm.ms.franquicia.infrastructure.input.web.adapter;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jscm.ms.franquicia.application.dto.FranquiciaResponseDto;
import com.jscm.ms.franquicia.application.dto.SucursalRequestDto;
import com.jscm.ms.franquicia.application.dto.SucursalResponseDto;
import com.jscm.ms.franquicia.application.handler.ISucursalHandler;
import com.jscm.ms.franquicia.application.mapper.ISucursalApplicationMapper;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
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
    public ResponseEntity<Void> addSucursal(@Valid @RequestBody SucursalRequestDto request) {
        handler.addSucursal(request);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @Operation(summary = "Get all")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "All returned", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = FranquiciaResponseDto.class)))),
            @ApiResponse(responseCode = "404", description = "No data found", content = @Content)
    })
    @GetMapping("")
    public ResponseEntity<List<SucursalResponseDto>> getSucursales() {
        List<SucursalResponseDto> response = mapper.toResponse(handler.getSucursales());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Operation(summary = "Get by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "returned", content = @Content(mediaType = "application/json", schema = @Schema(implementation = FranquiciaResponseDto.class))),
            @ApiResponse(responseCode = "204", description = "No data found", content = @Content)
    })
    @GetMapping("/{id:.+}")
    public ResponseEntity<SucursalResponseDto> getSucursalById(@PathVariable UUID id) {
        SucursalResponseDto response = mapper.toResponse(handler.getSucursalById(id));
        return ResponseEntity.status(response == null ? HttpStatus.NO_CONTENT : HttpStatus.OK).body(response);
    }

    @Operation(summary = "update")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Updated", content = @Content)
    })
    @PutMapping("")
    public ResponseEntity<Void> updateSucursal(@Valid @RequestBody SucursalRequestDto request) {
        handler.updateSucursal(request);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
