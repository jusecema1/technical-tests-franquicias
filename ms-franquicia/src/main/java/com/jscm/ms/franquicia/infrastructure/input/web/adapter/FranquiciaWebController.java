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

import com.jscm.ms.franquicia.application.dto.FranquiciaAddRequestDto;
import com.jscm.ms.franquicia.application.dto.FranquiciaUpdRequestDto;
import com.jscm.ms.franquicia.application.dto.FranquiciaResponseDto;
import com.jscm.ms.franquicia.application.dto.ProductoMayorStockResponseDto;
import com.jscm.ms.franquicia.application.handler.IFranquiciaHandler;
import com.jscm.ms.franquicia.application.handler.IProductoHandler;
import com.jscm.ms.franquicia.application.mapper.IFranquiciaApplicationMapper;
import com.jscm.ms.franquicia.application.mapper.IProductoApplicationMapper;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("franquicia")
@RequiredArgsConstructor
public class FranquiciaWebController {

    private final IFranquiciaHandler handler;
    private final IFranquiciaApplicationMapper mapper;
    private final IProductoHandler productoHandler;
    private final IProductoApplicationMapper productoMapper;

    @Operation(summary = "Add a new")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Created", content = @Content),
            @ApiResponse(responseCode = "409", description = "Already exists", content = @Content)
    })
    @PostMapping("")
    public ResponseEntity<Void> addFranquicia(@Valid @RequestBody FranquiciaAddRequestDto request) {
        handler.addFranquicia(request);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @Operation(summary = "Get all")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "All returned", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = FranquiciaResponseDto.class)))),
            @ApiResponse(responseCode = "404", description = "No data found", content = @Content)
    })
    @GetMapping("")
    public ResponseEntity<List<FranquiciaResponseDto>> getFranquicias() {
        List<FranquiciaResponseDto> response = mapper.toResponse(handler.getFranquicias());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Operation(summary = "Get by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "returned", content = @Content(mediaType = "application/json", schema = @Schema(implementation = FranquiciaResponseDto.class))),
            @ApiResponse(responseCode = "204", description = "No data found", content = @Content)
    })
    @GetMapping("/{id:.+}")
    public ResponseEntity<FranquiciaResponseDto> getFranquiciaById(@PathVariable UUID id) {
        FranquiciaResponseDto response = mapper.toResponse(handler.getFranquiciaById(id));
        return ResponseEntity.status(response == null ? HttpStatus.NO_CONTENT : HttpStatus.OK).body(response);
    }

    @Operation(summary = "update")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Updated", content = @Content)
    })
    @PutMapping("/{id:.+}")
    public ResponseEntity<Void> updateFranquicia(@PathVariable UUID id, @Valid @RequestBody FranquiciaUpdRequestDto request) {
        handler.updateFranquicia(id, request);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @Operation(summary = "Muestra los productos con más stock por sucursal de la franquicia")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Products returned", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductoMayorStockResponseDto.class))))
    })
    @GetMapping("/{id:.+}/productos/mayor-stock")
    public ResponseEntity<List<ProductoMayorStockResponseDto>> getMayorStockBySucursal(@PathVariable UUID id) {
        List<ProductoMayorStockResponseDto> response = productoMapper.toMayorStockResponse(
                productoHandler.getMayorStockByFranquicia(id));
        return ResponseEntity.ok(response);
    }

}
