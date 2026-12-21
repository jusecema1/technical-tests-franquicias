package com.jscm.ms.franquicia.infrastructure.output.jpa.mapper;

import java.util.List;
import java.util.UUID;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import com.jscm.ms.franquicia.domain.model.ProductoModel;
import com.jscm.ms.franquicia.infrastructure.output.jpa.entity.ProductoEntity;
import com.jscm.ms.franquicia.infrastructure.output.jpa.entity.SucursalEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface IProductoJpaMapper {

    List<ProductoModel> toModelList(List<ProductoEntity> entities);

    @Mapping(target = "sucursal", source = "sucursalId")
    ProductoEntity toEntity(ProductoModel model);

    @Mapping(target = "sucursalId", source = "sucursal")
    ProductoModel toModel(ProductoEntity entity);

    default SucursalEntity toSucursal(UUID id){
        if(id == null) return null;

        SucursalEntity entity =  new SucursalEntity();
        entity.setId(id);
        return entity;
    }

    default UUID toSucursald(SucursalEntity entity){
        return entity.getId();
    }

}
