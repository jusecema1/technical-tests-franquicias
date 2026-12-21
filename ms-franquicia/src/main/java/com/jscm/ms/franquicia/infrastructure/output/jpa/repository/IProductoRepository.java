package com.jscm.ms.franquicia.infrastructure.output.jpa.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jscm.ms.franquicia.infrastructure.output.jpa.entity.ProductoEntity;

public interface IProductoRepository extends JpaRepository<ProductoEntity, UUID> {

}
