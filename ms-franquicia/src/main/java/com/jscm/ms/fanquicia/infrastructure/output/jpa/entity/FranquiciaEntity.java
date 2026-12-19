package com.jscm.ms.fanquicia.infrastructure.output.jpa.entity;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "franquicias")
@Data
public class FranquiciaEntity {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "created_at")
    private Instant created_at;

    @Column(name = "updated_at")
    private String updated_at;

}
