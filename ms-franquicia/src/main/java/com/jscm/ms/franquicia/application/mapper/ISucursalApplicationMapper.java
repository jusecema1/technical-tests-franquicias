package com.jscm.ms.franquicia.application.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.jscm.ms.franquicia.application.dto.SucursalRequestDto;
import com.jscm.ms.franquicia.application.dto.SucursalResponseDto;
import com.jscm.ms.franquicia.domain.model.SucursalModel;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface ISucursalApplicationMapper {
    SucursalRequestDto toRequest(SucursalModel model);
    SucursalResponseDto toResponse(SucursalModel sucursal);

    SucursalModel toModel(SucursalRequestDto dto);
    List<SucursalResponseDto> toResponse(List<SucursalModel> sucursales);

}
