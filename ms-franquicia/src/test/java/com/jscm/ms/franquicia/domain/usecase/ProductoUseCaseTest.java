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

import com.jscm.ms.franquicia.domain.model.ProductoMayorStockModel;
import com.jscm.ms.franquicia.domain.model.ProductoModel;
import com.jscm.ms.franquicia.domain.spi.IProductoPersistencePort;

@ExtendWith(MockitoExtension.class)
class ProductoUseCaseTest {

    @Mock
    private IProductoPersistencePort persistencePort;

    private ProductoUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new ProductoUseCase(persistencePort);
    }

    @Test
    void saveProductoDelegatesModelToPersistencePort() {
        ProductoModel model = new ProductoModel(UUID.randomUUID(), UUID.randomUUID(), "Producto", 5);

        useCase.saveProducto(model);

        verify(persistencePort).save(model);
    }

    @Test
    void getProductosReturnsPersistenceResults() {
        List<ProductoModel> expected = List.of(
                new ProductoModel(UUID.randomUUID(), UUID.randomUUID(), "Producto A", 5),
                new ProductoModel(UUID.randomUUID(), UUID.randomUUID(), "Producto B", 8));
        when(persistencePort.findAll()).thenReturn(expected);

        List<ProductoModel> actual = useCase.getProductos();

        assertSame(expected, actual);
        verify(persistencePort).findAll();
    }

    @Test
    void getProductoByIdReturnsPersistenceResultForId() {
        UUID id = UUID.randomUUID();
        ProductoModel expected = new ProductoModel(id, UUID.randomUUID(), "Producto", 5);
        when(persistencePort.findById(id)).thenReturn(expected);

        ProductoModel actual = useCase.getProductoById(id);

        assertSame(expected, actual);
        verify(persistencePort).findById(id);
    }

    @Test
    void updateProductoDelegatesIdAndModelToPersistencePort() {
        UUID id = UUID.randomUUID();
        ProductoModel model = new ProductoModel(UUID.randomUUID(), UUID.randomUUID(), "Actualizado", 7);

        useCase.updateProducto(id, model);

        verify(persistencePort).update(id, model);
    }

    @Test
    void deleteProductoDelegatesIdToPersistencePort() {
        UUID id = UUID.randomUUID();

        useCase.deleteProducto(id);

        verify(persistencePort).delete(id);
    }

    @Test
    void getMayorStockByFranquiciaReturnsPersistenceResults() {
        UUID franquiciaId = UUID.randomUUID();
        List<ProductoMayorStockModel> expected = List.of(
                new ProductoMayorStockModel(UUID.randomUUID(), UUID.randomUUID(), "Norte", "Producto A", 12),
                new ProductoMayorStockModel(UUID.randomUUID(), UUID.randomUUID(), "Sur", "Producto B", 9));
        when(persistencePort.findMayorStockByFranquiciaId(franquiciaId)).thenReturn(expected);

        List<ProductoMayorStockModel> actual = useCase.getMayorStockByFranquicia(franquiciaId);

        assertSame(expected, actual);
        verify(persistencePort).findMayorStockByFranquiciaId(franquiciaId);
    }
}
