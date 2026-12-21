package com.jscm.ms.franquicia.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.jscm.ms.franquicia.application.handler.IFranquiciaHandler;
import com.jscm.ms.franquicia.application.handler.ISucursalHandler;
import com.jscm.ms.franquicia.application.handler.impl.FranquiciaHandlerImpl;
import com.jscm.ms.franquicia.application.handler.impl.SucursalHandlerImpl;
import com.jscm.ms.franquicia.application.mapper.IFranquiciaApplicationMapper;
import com.jscm.ms.franquicia.application.mapper.ISucursalApplicationMapper;
import com.jscm.ms.franquicia.domain.api.IFranquiciaServicePort;
import com.jscm.ms.franquicia.domain.api.ISucursalServicePort;
import com.jscm.ms.franquicia.domain.spi.IFranquiciaPersistencePort;
import com.jscm.ms.franquicia.domain.spi.ISucursalPersistencePort;
import com.jscm.ms.franquicia.domain.usecase.FranquiciaUseCase;
import com.jscm.ms.franquicia.domain.usecase.SucursalUseCase;
import com.jscm.ms.franquicia.infrastructure.output.jpa.adapter.FranquiciaJpaAdapter;
import com.jscm.ms.franquicia.infrastructure.output.jpa.adapter.SucursalJpaAdapter;
import com.jscm.ms.franquicia.infrastructure.output.jpa.mapper.IFranquiciaJpaMapper;
import com.jscm.ms.franquicia.infrastructure.output.jpa.mapper.ISucursalJpaMapper;
import com.jscm.ms.franquicia.infrastructure.output.jpa.repository.IFranquiciaRepository;
import com.jscm.ms.franquicia.infrastructure.output.jpa.repository.ISucursalRepository;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {
    private final IFranquiciaRepository franquiciaRepository;
    private final IFranquiciaJpaMapper franquiciaJpaMapper;
    private final IFranquiciaApplicationMapper franquiciaApplicationMapper;

    private final ISucursalRepository sucursalRepository;
    private final ISucursalJpaMapper sucursalJpaMapper;
    private final ISucursalApplicationMapper sucursalApplicationMapper;

    @Bean
    public IFranquiciaPersistencePort franquiciaPersistencePort() {
        return new FranquiciaJpaAdapter(franquiciaRepository, franquiciaJpaMapper);
    }

    @Bean
    public IFranquiciaServicePort franquiciaServicePort() {
        return new FranquiciaUseCase(franquiciaPersistencePort());
    }

    @Bean
    public IFranquiciaHandler franquiciaHandler() {
        return new FranquiciaHandlerImpl(franquiciaServicePort(), franquiciaApplicationMapper);
    }

    @Bean
    public ISucursalPersistencePort sucursalPersistencePort() {
        return new SucursalJpaAdapter(sucursalRepository, sucursalJpaMapper);
    }

    @Bean
    public ISucursalServicePort sucursalServicePort() {
        return new SucursalUseCase(sucursalPersistencePort());
    }

    @Bean
    public ISucursalHandler sucursalHandler() {
        return new SucursalHandlerImpl(sucursalServicePort(), sucursalApplicationMapper);
    }
}
