package com.jscm.ms.franquicia.infrastructure.output.jpa.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jscm.ms.franquicia.infrastructure.output.jpa.entity.ProductoEntity;
import com.jscm.ms.franquicia.infrastructure.output.jpa.mapper.ProductoMayorStockProjection;

public interface IProductoRepository extends JpaRepository<ProductoEntity, UUID> {

  @Query("""
      SELECT p.id AS id,
             s.id AS sucursalId,
             s.nombre AS sucursalNombre,
             p.nombre AS nombre,
             p.cantidad AS cantidad
      FROM ProductoEntity p
      JOIN p.sucursal s
      WHERE s.franquicia.id = :franquiciaId
        AND p.cantidad = (
            SELECT MAX(p2.cantidad)
            FROM ProductoEntity p2
            WHERE p2.sucursal.id = s.id
        )
      ORDER BY s.nombre, p.nombre
      """)
  List<ProductoMayorStockProjection> findMayorStockByFranquiciaId(
      @Param("franquiciaId") UUID franquiciaId);

}
