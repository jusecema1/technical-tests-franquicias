package com.jscm.ms.franquicia.infrastructure.input.web.adapter;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jscm.ms.franquicia.application.dto.ProductoAddRequestDto;
import com.jscm.ms.franquicia.application.dto.ProductoResponseDto;
import com.jscm.ms.franquicia.application.dto.ProductoUpdRequestDto;
import com.jscm.ms.franquicia.application.handler.IProductoHandler;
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
@RequestMapping("producto")
@RequiredArgsConstructor
public class ProductoWebController {

    private final IProductoHandler handler;
    private final IProductoApplicationMapper mapper;

    @Operation(summary = "Add a new")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Created", content = @Content),
            @ApiResponse(responseCode = "409", description = "Already exists", content = @Content)
    })
    @PostMapping("")
    public ResponseEntity<Void> addProducto(@Valid @RequestBody ProductoAddRequestDto request) {
        handler.addProducto(request);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @Operation(summary = "Get all")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "All returned", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductoResponseDto.class)))),
            @ApiResponse(responseCode = "404", description = "No data found", content = @Content)
    })
    @GetMapping("")
    public ResponseEntity<List<ProductoResponseDto>> getProductos() {
        List<ProductoResponseDto> response = mapper.toResponse(handler.getProductos());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Operation(summary = "Get by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "returned", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductoResponseDto.class))),
            @ApiResponse(responseCode = "204", description = "No data found", content = @Content)
    })
    @GetMapping("/{id:.+}")
    public ResponseEntity<ProductoResponseDto> getProductoById(@PathVariable UUID id) {
        ProductoResponseDto response = mapper.toResponse(handler.getProductoById(id));
        return ResponseEntity.status(response == null ? HttpStatus.NO_CONTENT : HttpStatus.OK).body(response);
    }

    @Operation(summary = "update")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Updated", content = @Content)
    })
    @PutMapping("/{id:.+}")
    public ResponseEntity<Void> updateProducto(@PathVariable UUID id, @Valid @RequestBody ProductoUpdRequestDto request) {
        handler.updateProducto(id, request);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @Operation(summary = "delete")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "deleted", content = @Content)
    })
    @DeleteMapping("/{id:.+}")
    public ResponseEntity<Void> updateProducto(@PathVariable UUID id) {
        handler.deleteProducto(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
