package com.jscm.ms.franquicia.infrastructure.output.jpa.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jscm.ms.franquicia.infrastructure.output.jpa.entity.FranquiciaEntity;

public interface IFranquiciaRepository extends JpaRepository<FranquiciaEntity, UUID> {

}
