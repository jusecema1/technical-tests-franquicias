package com.jscm.ms.fanquicia.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.jscm.ms.fanquicia.application.handler.IFranquiciaHandler;
import com.jscm.ms.fanquicia.application.handler.impl.FranquiciaHandler;
import com.jscm.ms.fanquicia.application.mapper.IFranquiciaApplicationMapper;
import com.jscm.ms.fanquicia.domain.api.IFranquiciaServicePort;
import com.jscm.ms.fanquicia.domain.spi.IFranquiciaPersistencePort;
import com.jscm.ms.fanquicia.domain.usecase.FranquiciaUseCase;
import com.jscm.ms.fanquicia.infrastructure.output.jpa.adapter.FranquiciaJpaAdapter;
import com.jscm.ms.fanquicia.infrastructure.output.jpa.mapper.IFranquiciaJpaMapper;
import com.jscm.ms.fanquicia.infrastructure.output.jpa.repository.IFranquiciaRepository;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {
    private final IFranquiciaRepository franquiciaRepository;
    private final IFranquiciaJpaMapper franquiciaJpaMapper;
    private final IFranquiciaApplicationMapper franquiciaApplicationMapper;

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
        return new FranquiciaHandler(franquiciaServicePort(), franquiciaApplicationMapper);
    }
}
