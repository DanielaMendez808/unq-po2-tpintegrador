package reportes;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import catalogoEItems.Item;
import gestionDePedido.EstadoDePedido;
import gestionDePedido.Pedido;
import gestionDePedido.TipoDeEstado;

class ReporteDeProductosMasVendidosTest {

	private LocalDate desde;
    private LocalDate hasta;
    private Pedido valido;
    private Pedido fueraDePeriodo;
    private Pedido estadoInvalido;
    private EstadoDePedido estado;
    private ReporteDeProductosMasVendidos reporte;
    private List<Pedido> pedidos;
    private Item mouse;
    private Item teclado;

    @BeforeEach
    void setUp() {
    	
    	desde = LocalDate.of(2026, 1, 1);
        hasta = LocalDate.of(2026, 1, 31);
        
        mouse = mock(Item.class);
    	when(mouse.getNombre()).thenReturn("Mouse");
        when(mouse.precioBaseCalculado()).thenReturn(2000.00);
        
        teclado = mock(Item.class);
    	when(teclado.getNombre()).thenReturn("Teclado");
        when(teclado.precioBaseCalculado()).thenReturn(3000.00);
        
        valido = mock(Pedido.class);
        estado = mock(EstadoDePedido.class);
        when(estado.getTipo()).thenReturn(TipoDeEstado.ENTREGADO);
        when(valido.getEstadoDePedido()).thenReturn(estado);
        when(valido.getFecha()).thenReturn(LocalDate.of(2026, 1, 5));
        when(valido.getCarrito()).thenReturn(Arrays.asList(mouse, mouse, teclado));
        
        fueraDePeriodo = mock(Pedido.class);
        estado = mock(EstadoDePedido.class);
        when(estado.getTipo()).thenReturn(TipoDeEstado.ENTREGADO);
        when(fueraDePeriodo.getEstadoDePedido()).thenReturn(estado);
        when(fueraDePeriodo.getFecha()).thenReturn(LocalDate.of(2026, 5, 15));
        when(fueraDePeriodo.getCarrito()).thenReturn(Arrays.asList(teclado, teclado));
        
        estadoInvalido = mock(Pedido.class);
        estado = mock(EstadoDePedido.class);
        when(estado.getTipo()).thenReturn(TipoDeEstado.ENPREPARACION);
        when(estadoInvalido.getEstadoDePedido()).thenReturn(estado);
        when(estadoInvalido.getFecha()).thenReturn(LocalDate.of(2026, 1, 10));
        when(estadoInvalido.getCarrito()).thenReturn(Collections.emptyList());
        
        pedidos = Arrays.asList(valido, fueraDePeriodo, estadoInvalido);
        reporte = new ReporteDeProductosMasVendidos(desde, hasta, pedidos);
        
    }
    
    @Test
    void testDeFiltrarPedidos() {
        List<Pedido> filtrados = reporte.filtrarPedidosEnPeriodo(pedidos);

        assertEquals(1, filtrados.size());
        assertTrue(filtrados.contains(valido));
    }
    
    @Test
    void testOrdernarPorMasVendidos() {
    	List<ItemVendido> ordenados = reporte.ordenarProductosMasVendidos();

    	assertEquals(2, ordenados.size());
        assertEquals("Mouse", ordenados.get(0).getNombre());
        assertEquals(2, ordenados.get(0).getCantUnidades());
        assertEquals("Teclado", ordenados.get(1).getNombre());
        assertEquals(1, ordenados.get(1).getCantUnidades());
    }
    
}
