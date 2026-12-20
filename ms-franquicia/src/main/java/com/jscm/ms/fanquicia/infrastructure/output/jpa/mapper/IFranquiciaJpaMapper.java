package com.jscm.ms.fanquicia.infrastructure.output.jpa.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.jscm.ms.fanquicia.domain.model.FranquiciaModel;
import com.jscm.ms.fanquicia.infrastructure.output.jpa.entity.FranquiciaEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface IFranquiciaJpaMapper {

    FranquiciaEntity toEntity(FranquiciaModel model);

    FranquiciaModel toModel(FranquiciaEntity entoty);

}
