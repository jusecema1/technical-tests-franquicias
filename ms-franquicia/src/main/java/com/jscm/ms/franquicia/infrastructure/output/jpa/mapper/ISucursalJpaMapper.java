package com.jscm.ms.franquicia.infrastructure.output.jpa.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.jscm.ms.franquicia.domain.model.SucursalModel;
import com.jscm.ms.franquicia.infrastructure.output.jpa.entity.SucursalEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface ISucursalJpaMapper {

    SucursalEntity toEntity(SucursalModel model);

    SucursalModel toModel(SucursalEntity entity);

}
