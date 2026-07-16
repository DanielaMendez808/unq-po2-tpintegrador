package gestionDePedido;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Exceptions.ErrorAlCambiarEstadoDePedido;
import catalogoEItems.Producto;
import notificaciones.PedidoObserver;

class TestBorrador {
	Usuario Dani;
	Direccion direccionDeCasa;
	Sucursal Ezpeleta;
	Producto cargador;
	Producto cable;
	Pedido pedidoDeDani;
	List<PedidoObserver> suscriptores;
	PedidoObserver observer;
	
	
	@BeforeEach
	void setUp() {
		observer = mock(PedidoObserver.class);
		suscriptores = new ArrayList<>();
        suscriptores.add(observer);
		Ezpeleta = new Sucursal("Sucursal Ezpeleta");
		direccionDeCasa= new Direccion("Sucre","Ezpeleta","1882");
		Dani=new Usuario(43626209,"Daniela Mendez","cbuGenerico","MercadoPago","Visa","danieladelcarmenmendez@gmail.com",direccionDeCasa,Ezpeleta,new EnvioEstandar());
		cargador = new Producto("Cargador tipo C", "Motorola", "Electronica", "Carga rapida", 10.00, 100.00, 0.0,
				Ezpeleta);
		cable = new Producto("Cable USB-C", "Motorola", "Electronica", "1 metro", 10.00, 200.00, 0.0, Ezpeleta);
		pedidoDeDani= new Pedido(Dani, LocalDate.of(2026, 9, 6));
	
	}
	@Test
	void testPasarDeBorradorACancelado() {
		assertEquals(pedidoDeDani.getBorrador(),pedidoDeDani.getEstadoActual());
		pedidoDeDani.getEstadoActual().cancelar();
		assertEquals(pedidoDeDani.getCancelado(),pedidoDeDani.getEstadoActual());
		
	}
	@Test
	void testPasarDeEnPreparacionrAEnviado() {
		assertEquals(pedidoDeDani.getBorrador(),pedidoDeDani.getEstadoActual());
		pedidoDeDani.getEstadoActual().confirmar();
		pedidoDeDani.getEstadoActual().preparar();
		pedidoDeDani.getEstadoActual().enviar();

		assertEquals(pedidoDeDani.getEnviado(),pedidoDeDani.getEstadoActual());
		
	}
	@Test
	void testPasarDeEnviadoAEntregar() {
		assertEquals(pedidoDeDani.getBorrador(),pedidoDeDani.getEstadoActual());
		pedidoDeDani.getEstadoActual().confirmar();
		pedidoDeDani.getEstadoActual().preparar();
		pedidoDeDani.getEstadoActual().enviar();
		pedidoDeDani.getEstadoActual().entregar();
		assertEquals(pedidoDeDani.getEntregado(),pedidoDeDani.getEstadoActual());
		
	}
	@Test
	void testPasarDeEnviadoACancelado() {
		assertEquals(pedidoDeDani.getBorrador(),pedidoDeDani.getEstadoActual());
		pedidoDeDani.getEstadoActual().confirmar();
		pedidoDeDani.getEstadoActual().preparar();
		pedidoDeDani.getEstadoActual().enviar();
		pedidoDeDani.getEstadoActual().cancelar();
		assertEquals(pedidoDeDani.getCancelado(),pedidoDeDani.getEstadoActual());
		
	}
	@Test
	void testFallaAlPasarDeEntregadoACancelado() {
		assertEquals(pedidoDeDani.getBorrador(),pedidoDeDani.getEstadoActual());
		pedidoDeDani.getEstadoActual().confirmar();
		pedidoDeDani.getEstadoActual().preparar();
		pedidoDeDani.getEstadoActual().enviar();
		pedidoDeDani.getEstadoActual().entregar();
		assertThrows(ErrorAlCambiarEstadoDePedido.class, () -> {
		       pedidoDeDani.getEstadoActual().cancelar();
		    });
	}
	@Test
	void testFallaAlPasarDeConfirmadoAConfirmado() {
		assertEquals(pedidoDeDani.getBorrador(),pedidoDeDani.getEstadoActual());
		pedidoDeDani.getEstadoActual().confirmar();
		pedidoDeDani.getEstadoActual().preparar();
		assertThrows(ErrorAlCambiarEstadoDePedido.class, () -> {
		       pedidoDeDani.getEstadoActual().confirmar();
		    });
	}
	@Test
	void testFallaAlPasarDeBorradorAEnPreparacion() {
		assertEquals(pedidoDeDani.getBorrador(),pedidoDeDani.getEstadoActual());
		assertThrows(ErrorAlCambiarEstadoDePedido.class, () -> {
		       pedidoDeDani.getEstadoActual().preparar();
		    });
	}
	@Test
	void testFallaAlPasarDeBorradorAEntrgado() {
		assertEquals(pedidoDeDani.getBorrador(),pedidoDeDani.getEstadoActual());
		assertThrows(ErrorAlCambiarEstadoDePedido.class, () -> {
		       pedidoDeDani.getEstadoActual().entregar();
		    });
	}
	@Test
	void testFallaAlQuererAgregarItemEnPedidoCancelado() {
		assertEquals(pedidoDeDani.getBorrador(),pedidoDeDani.getEstadoActual());
		pedidoDeDani.getEstadoActual().cancelar();
		assertThrows(ErrorAlCambiarEstadoDePedido.class, () -> {
		       pedidoDeDani.getEstadoActual().agregarItem(cable);
		    });
	}
	@Test
	void testFallaAlQuererQuitarItemEnPedidoCancelado() {
		assertEquals(pedidoDeDani.getBorrador(),pedidoDeDani.getEstadoActual());
		pedidoDeDani.getEstadoActual().cancelar();
		assertThrows(ErrorAlCambiarEstadoDePedido.class, () -> {
		       pedidoDeDani.getEstadoActual().quitarItem(cable);
		    });
	}

}
