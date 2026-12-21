package com.jscm.ms.franquicia.infrastructure.output.jpa.mapper;

import java.util.UUID;

public interface ProductoMayorStockProjection {

    UUID getId();

    UUID getSucursalId();

    String getSucursalNombre();

    String getNombre();

    int getCantidad();
}
