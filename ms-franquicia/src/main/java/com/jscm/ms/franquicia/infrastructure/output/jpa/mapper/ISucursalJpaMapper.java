package com.jscm.ms.franquicia.infrastructure.output.jpa.mapper;

import java.util.List;
import java.util.UUID;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.jscm.ms.franquicia.domain.model.SucursalModel;
import com.jscm.ms.franquicia.infrastructure.output.jpa.entity.FranquiciaEntity;
import com.jscm.ms.franquicia.infrastructure.output.jpa.entity.SucursalEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface ISucursalJpaMapper {

    @Mapping(target = "franquicia", source = "franquiciaId")
    SucursalEntity toEntity(SucursalModel model);

    @Mapping(target = "franquiciaId", source = "franquicia")
    SucursalModel toModel(SucursalEntity entity);

    List<SucursalModel> toModelList(List<SucursalEntity> entities);

    default FranquiciaEntity toFranquicia(UUID id){
        if(id == null) return null;

        FranquiciaEntity entity =  new FranquiciaEntity();
        entity.setId(id);
        return entity;
    }
    default UUID toFranquiciaId(FranquiciaEntity entity){
        if(entity == null) return null;
        return entity.getId();
    }

}
