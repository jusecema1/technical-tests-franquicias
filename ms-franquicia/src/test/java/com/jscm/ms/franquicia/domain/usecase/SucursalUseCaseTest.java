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

import com.jscm.ms.franquicia.domain.model.SucursalModel;
import com.jscm.ms.franquicia.domain.spi.ISucursalPersistencePort;

@ExtendWith(MockitoExtension.class)
class SucursalUseCaseTest {

    @Mock
    private ISucursalPersistencePort persistencePort;

    private SucursalUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new SucursalUseCase(persistencePort);
    }

    @Test
    void saveSucursalDelegatesModelToPersistencePort() {
        SucursalModel model = new SucursalModel(UUID.randomUUID(), UUID.randomUUID(), "Centro");

        useCase.saveSucursal(model);

        verify(persistencePort).save(model);
    }

    @Test
    void getSucursalesReturnsPersistenceResults() {
        List<SucursalModel> expected = List.of(
                new SucursalModel(UUID.randomUUID(), UUID.randomUUID(), "Norte"),
                new SucursalModel(UUID.randomUUID(), UUID.randomUUID(), "Sur"));
        when(persistencePort.findAll()).thenReturn(expected);

        List<SucursalModel> actual = useCase.getSucursales();

        assertSame(expected, actual);
        verify(persistencePort).findAll();
    }

    @Test
    void getSucursalByIdReturnsPersistenceResultForId() {
        UUID id = UUID.randomUUID();
        SucursalModel expected = new SucursalModel(id, UUID.randomUUID(), "Occidente");
        when(persistencePort.findById(id)).thenReturn(expected);

        SucursalModel actual = useCase.getSucursalById(id);

        assertSame(expected, actual);
        verify(persistencePort).findById(id);
    }

    @Test
    void updateSucursalDelegatesModelToPersistencePort() {
        SucursalModel model = new SucursalModel(UUID.randomUUID(), UUID.randomUUID(), "Renovada");

        useCase.updateSucursal(model);

        verify(persistencePort).update(model);
    }
}
