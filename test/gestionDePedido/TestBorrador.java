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
		pedidoDeDani= new Pedido(Dani, new Borrador(pedidoDeDani), new ArrayList<>(), LocalDate.of(2026, 9, 6), suscriptores);
	
	}
	@Test
	void testPasarDeBorradorACancelado() {
		assertEquals( TipoDeEstado.BORRADOR,pedidoDeDani.getEstadoActual().getTipo());
		pedidoDeDani.getEstadoActual().cancelar();
		assertEquals( TipoDeEstado.CANCELADO,pedidoDeDani.getEstadoActual().getTipo());
		
	}
	@Test
	void testPasarDeEnPreparacionrAEnviado() {
		assertEquals( TipoDeEstado.BORRADOR,pedidoDeDani.getEstadoActual().getTipo());
		pedidoDeDani.getEstadoActual().confirmar();
		pedidoDeDani.getEstadoActual().preparar();
		pedidoDeDani.getEstadoActual().enviar();

		assertEquals( TipoDeEstado.ENVIADO,pedidoDeDani.getEstadoActual().getTipo());
		
	}
	@Test
	void testPasarDeEnviadoAEntregar() {
		assertEquals( TipoDeEstado.BORRADOR,pedidoDeDani.getEstadoActual().getTipo());
		pedidoDeDani.getEstadoActual().confirmar();
		pedidoDeDani.getEstadoActual().preparar();
		pedidoDeDani.getEstadoActual().enviar();
		pedidoDeDani.getEstadoActual().entregar();
		assertEquals( TipoDeEstado.ENTREGADO,pedidoDeDani.getEstadoActual().getTipo());
		
	}
	@Test
	void testPasarDeEnviadoACancelado() {
		assertEquals( TipoDeEstado.BORRADOR,pedidoDeDani.getEstadoActual().getTipo());
		pedidoDeDani.getEstadoActual().confirmar();
		pedidoDeDani.getEstadoActual().preparar();
		pedidoDeDani.getEstadoActual().enviar();
		pedidoDeDani.getEstadoActual().cancelar();
		assertEquals( TipoDeEstado.CANCELADO,pedidoDeDani.getEstadoActual().getTipo());
		
	}
	@Test
	void testFallaAlPasarDeEntregadoACancelado() {
		assertEquals( TipoDeEstado.BORRADOR,pedidoDeDani.getEstadoActual().getTipo());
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
		assertEquals( TipoDeEstado.BORRADOR,pedidoDeDani.getEstadoActual().getTipo());
		pedidoDeDani.getEstadoActual().confirmar();
		pedidoDeDani.getEstadoActual().preparar();
		assertThrows(ErrorAlCambiarEstadoDePedido.class, () -> {
		       pedidoDeDani.getEstadoActual().confirmar();
		    });
	}
	@Test
	void testFallaAlPasarDeBorradorAEnPreparacion() {
		assertEquals( TipoDeEstado.BORRADOR,pedidoDeDani.getEstadoActual().getTipo());
		assertThrows(ErrorAlCambiarEstadoDePedido.class, () -> {
		       pedidoDeDani.getEstadoActual().preparar();
		    });
	}
	@Test
	void testFallaAlPasarDeBorradorAEntrgado() {
		assertEquals( TipoDeEstado.BORRADOR,pedidoDeDani.getEstadoActual().getTipo());
		assertThrows(ErrorAlCambiarEstadoDePedido.class, () -> {
		       pedidoDeDani.getEstadoActual().entregar();
		    });
	}
	@Test
	void testFallaAlQuererAgregarItemEnPedidoCancelado() {
		assertEquals( TipoDeEstado.BORRADOR,pedidoDeDani.getEstadoActual().getTipo());
		pedidoDeDani.getEstadoActual().cancelar();
		assertThrows(ErrorAlCambiarEstadoDePedido.class, () -> {
		       pedidoDeDani.getEstadoActual().agregarItem(cable);
		    });
	}
	@Test
	void testFallaAlQuererQuitarItemEnPedidoCancelado() {
		assertEquals( TipoDeEstado.BORRADOR,pedidoDeDani.getEstadoActual().getTipo());
		pedidoDeDani.getEstadoActual().cancelar();
		assertThrows(ErrorAlCambiarEstadoDePedido.class, () -> {
		       pedidoDeDani.getEstadoActual().quitarItem(cable);
		    });
	}
	
	
	
	
	
	

}
