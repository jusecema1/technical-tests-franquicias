package com.jscm.ms.franquicia.application.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.jscm.ms.franquicia.application.dto.FranquiciaAddRequestDto;
import com.jscm.ms.franquicia.application.dto.FranquiciaResponseDto;
import com.jscm.ms.franquicia.application.dto.FranquiciaUpdRequestDto;
import com.jscm.ms.franquicia.domain.model.FranquiciaModel;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface IFranquiciaApplicationMapper {
    FranquiciaAddRequestDto toRequest(FranquiciaModel model);
    FranquiciaResponseDto toResponse(FranquiciaModel model);

    FranquiciaModel toModel(FranquiciaAddRequestDto request);
    FranquiciaModel toModel(FranquiciaUpdRequestDto request);
    List<FranquiciaResponseDto> toResponse(List<FranquiciaModel> modelList);
}
