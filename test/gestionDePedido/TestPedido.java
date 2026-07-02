package gestionDePedido;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import catalogoEItems.AppEcommerce;
import catalogoEItems.Item;
import notificaciones.PedidoObserver;

class TestPedido {
	Usuario usuario;
	PedidoObserver observer;
	List<PedidoObserver> suscriptores;
	Item item1;
	Item item2;
	Pedido pedido;
	EstadoDePedido confirmado;
	
	
	@BeforeEach
	void setUp() {
		AppEcommerce.getInstancia().getHistorialDePedidos().clear();
		usuario = mock(Usuario.class);
        observer = mock(PedidoObserver.class);
        suscriptores = new ArrayList<>();
        suscriptores.add(observer);
        item1 = mock(Item.class);
        item2 = mock(Item.class);
        
        pedido= new Pedido(usuario, new Borrador(pedido), new ArrayList<>(), LocalDate.of(2026, 9, 6), suscriptores);
        confirmado= new Confirmado(pedido);
        
        when(item1.precioBaseCalculado()).thenReturn(150.0);
        when(item2.precioBaseCalculado()).thenReturn(250.0);
        
        
	}

	@Test
	void TestCreoUnPedidoYSeAgregaAApp() {
		EstadoDePedido estadoProntoASerSuplantado = mock(EstadoDePedido.class);
        Pedido pedido = new Pedido(usuario, estadoProntoASerSuplantado, new ArrayList<>(), LocalDate.of(2026, 9, 6), suscriptores);
        assertTrue(AppEcommerce.getInstancia().getHistorialDePedidos().contains(pedido));
	}
	
	@Test
	void testDeSumaDePreciosDeItemsEnPedido() {
		pedido.getEstadoActual().agregarItem(item1);
		pedido.getEstadoActual().agregarItem(item2);
	assertEquals(400.0,pedido.precioAPagar());
	}
	
	@Test
	void testFallaSiPasaDeCanceladoAEnviado() {
		
		
	}


}
