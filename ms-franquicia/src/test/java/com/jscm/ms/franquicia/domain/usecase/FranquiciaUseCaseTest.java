package com.jscm.ms.franquicia.domain.usecase;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.jscm.ms.franquicia.domain.model.FranquiciaModel;
import com.jscm.ms.franquicia.domain.spi.IFranquiciaPersistencePort;

@ExtendWith(MockitoExtension.class)
class FranquiciaUseCaseTest {

    @Mock
    private IFranquiciaPersistencePort persistencePort;

    private FranquiciaUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new FranquiciaUseCase(persistencePort);
    }

    @Test
    void saveFranquiciaDelegatesModelToPersistencePort() {
        FranquiciaModel model = new FranquiciaModel(UUID.randomUUID(), "Centro");

        useCase.saveFranquicia(model);

        verify(persistencePort).save(model);
    }

    @Test
    void getFranquiciasReturnsPersistenceResults() {
        List<FranquiciaModel> expected = List.of(
                new FranquiciaModel(UUID.randomUUID(), "Norte"),
                new FranquiciaModel(UUID.randomUUID(), "Sur"));
        when(persistencePort.findAll()).thenReturn(expected);

        List<FranquiciaModel> actual = useCase.getFranquicias();

        assertSame(expected, actual);
        verify(persistencePort).findAll();
    }

    @Test
    void getFranquiciaByIdReturnsPersistenceResultForId() {
        UUID id = UUID.randomUUID();
        FranquiciaModel expected = new FranquiciaModel(id, "Occidente");
        when(persistencePort.findById(id)).thenReturn(expected);

        FranquiciaModel actual = useCase.getFranquiciaById(id);

        assertSame(expected, actual);
        verify(persistencePort).findById(id);
    }

    @Test
    void updateFranquiciaDelegatesIdAndModelToPersistencePort() {
        UUID id = UUID.randomUUID();
        FranquiciaModel model = new FranquiciaModel(UUID.randomUUID(), "Renovada");

        useCase.updateFranquicia(id, model);

        verify(persistencePort).update(id, model);
    }
}
