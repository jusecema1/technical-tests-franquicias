package com.jscm.ms.fanquicia.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.jscm.ms.fanquicia.application.dto.FranquiciaRequestDto;
import com.jscm.ms.fanquicia.domain.model.FranquiciaModel;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface IFranquiciaApplicationMapper {
    FranquiciaRequestDto toDto(FranquiciaModel model);

    FranquiciaModel toModel(FranquiciaRequestDto dto);
}
