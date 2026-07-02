package catalogoEItems;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Exceptions.ErrorDeCatalogo;
import gestionDePedido.Pedido;
import reportes.Reporte;

class TestApp{

    private AppEcommerce app;

    @BeforeEach
    void setUp() {
        app = AppEcommerce.getInstancia();
        app.getCatalogo().clear();
        app.getHistorialDePedidos().clear();
        app.getReportes().clear();
    }

    @Test
    void testEsUnicoSingleton() {
        AppEcommerce otraInstancia = AppEcommerce.getInstancia();
        assertSame(app, otraInstancia);
    }

    @Test
    void testAgregarItemAlCatalogo() {
        Item itemMock = mock(Item.class);
        app.agregarItem(itemMock);
        assertEquals(1, app.getCatalogo().size());
        assertTrue(app.itemEstaEnElCatalogo(itemMock));
    }

    @Test
    void testEliminarItemDelCatalogoConExito() {
        Item itemMock = mock(Item.class);
        app.agregarItem(itemMock);
        assertDoesNotThrow(() -> app.eliminarItemDelCatalogo(itemMock));
        assertFalse(app.itemEstaEnElCatalogo(itemMock));
        assertTrue(app.getCatalogo().isEmpty());
    }

    @Test
    void testEliminarItemInexistenteLanzaExcepcion() {
        Item itemNoGuardado = mock(Item.class);
        when(itemNoGuardado.getNombre()).thenReturn("Teclado Gamer");
        assertThrows(ErrorDeCatalogo.class, () -> {
            app.eliminarItemDelCatalogo(itemNoGuardado);
        });
    }

    @Test
    void testAgregarPedidoAHistorial() {
        Pedido pedido = mock(Pedido.class);
        app.agregarPedidoAHistorial(pedido);

        assertEquals(1, app.getHistorialDePedidos().size());
        assertTrue(app.getHistorialDePedidos().contains(pedido));
    }
    @Test
    void testListaDeReportesArrancaVaciaYEsModificable() {
        Reporte reporte = mock(Reporte.class);
        assertTrue(app.getReportes().isEmpty());
        app.getReportes().add(reporte);
        assertEquals(1, app.getReportes().size());
    }

    
}
