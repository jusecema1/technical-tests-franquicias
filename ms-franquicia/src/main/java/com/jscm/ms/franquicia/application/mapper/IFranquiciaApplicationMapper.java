package com.jscm.ms.franquicia.application.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.jscm.ms.franquicia.application.dto.FranquiciaRequestDto;
import com.jscm.ms.franquicia.application.dto.FranquiciaResponseDto;
import com.jscm.ms.franquicia.domain.model.FranquiciaModel;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface IFranquiciaApplicationMapper {
    FranquiciaRequestDto toRequest(FranquiciaModel model);
    FranquiciaResponseDto toResponse(FranquiciaModel model);

    FranquiciaModel toModel(FranquiciaRequestDto request);
    List<FranquiciaResponseDto> toResponse(List<FranquiciaModel> modelList);
}
