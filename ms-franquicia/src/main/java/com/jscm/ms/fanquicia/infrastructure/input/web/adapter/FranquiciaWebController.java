package com.jscm.ms.fanquicia.infrastructure.input.web.adapter;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jscm.ms.fanquicia.application.dto.FranquiciaRequestDto;
import com.jscm.ms.fanquicia.application.handler.IFranquiciaHandler;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("franquicia")
@RequiredArgsConstructor
public class FranquiciaWebController {

    private final IFranquiciaHandler handler;

    @Operation(summary = "Add a new")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Created", content = @Content),
            @ApiResponse(responseCode = "409", description = "Already exists", content = @Content)
    })
    @PostMapping("")
    public ResponseEntity<Void> addFranquicia(@Valid @RequestBody FranquiciaRequestDto request) {
        handler.addFranquicia(request);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

}
