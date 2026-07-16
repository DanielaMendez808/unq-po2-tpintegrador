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

class ReporteDeProductosMasVendidosTest {

	private LocalDate desde;
    private LocalDate hasta;
    private Pedido valido;
    private Pedido fueraDePeriodo;
    private Pedido estadoInvalido;
    private EstadoDePedido entregado;
    private EstadoDePedido enPreparacion;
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
        entregado = mock(EstadoDePedido.class);
        when(valido.getEntregado()).thenReturn(entregado);
        when(valido.getEstadoActual()).thenReturn(entregado);
        when(valido.getFecha()).thenReturn(LocalDate.of(2026, 1, 5));
        when(valido.getCarrito()).thenReturn(Arrays.asList(mouse, mouse, teclado));
        
        fueraDePeriodo = mock(Pedido.class);
        when(fueraDePeriodo.getEntregado()).thenReturn(entregado);
        when(fueraDePeriodo.getEstadoActual()).thenReturn(entregado);
        when(fueraDePeriodo.getFecha()).thenReturn(LocalDate.of(2026, 5, 15));
        when(fueraDePeriodo.getCarrito()).thenReturn(Arrays.asList(teclado, teclado));
        
        estadoInvalido = mock(Pedido.class);
        enPreparacion = mock(EstadoDePedido.class);
        when(estadoInvalido.getEntregado()).thenReturn(entregado);
        when(estadoInvalido.getEstadoActual()).thenReturn(enPreparacion);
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
