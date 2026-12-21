package com.jscm.ms.franquicia.application.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.jscm.ms.franquicia.application.dto.ProductoAddRequestDto;
import com.jscm.ms.franquicia.application.dto.ProductoMayorStockResponseDto;
import com.jscm.ms.franquicia.application.dto.ProductoResponseDto;
import com.jscm.ms.franquicia.application.dto.ProductoUpdRequestDto;
import com.jscm.ms.franquicia.domain.model.ProductoMayorStockModel;
import com.jscm.ms.franquicia.domain.model.ProductoModel;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface IProductoApplicationMapper {

    List<ProductoResponseDto> toResponse(List<ProductoModel> modelList);

    ProductoResponseDto toResponse(ProductoModel productos);

    ProductoModel toModel(ProductoAddRequestDto request);

    ProductoModel toModel(ProductoUpdRequestDto request);

    List<ProductoMayorStockResponseDto> toMayorStockResponse(List<ProductoMayorStockModel> products);
}
