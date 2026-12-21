package com.jscm.ms.franquicia.infrastructure.output.jpa.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.jscm.ms.franquicia.domain.model.FranquiciaModel;
import com.jscm.ms.franquicia.infrastructure.output.jpa.entity.FranquiciaEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface IFranquiciaJpaMapper {

    FranquiciaEntity toEntity(FranquiciaModel model);

    FranquiciaModel toModel(FranquiciaEntity entity);

    List<FranquiciaModel> toModelList(List<FranquiciaEntity> entities);

}
