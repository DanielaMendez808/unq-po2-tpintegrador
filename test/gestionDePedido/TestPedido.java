package gestionDePedido;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Exceptions.ErrorAlCambiarEstadoDePedido;
import Exceptions.ErrorDeStockInsuficiente;
import catalogoEItems.AppEcommerce;
import catalogoEItems.Item;
import catalogoEItems.Paquete;
import catalogoEItems.Producto;
import notificaciones.PedidoObserver;

class TestPedido {
	Usuario usuario;
	Usuario Dani;
	PedidoObserver observer;
	List<PedidoObserver> suscriptores;
	Item item1;
	Item item2;
	Pedido pedido;
	Pedido pedidoDeDani;
	EstadoDePedido confirmado;
	private Paquete kitCable;
	private Paquete kitCableYCargador;
	private Producto cargador;
	private Producto cable;
	private Sucursal Ezpeleta;
	private Sucursal Quilmes;
	private Direccion direccionDeCasa;
	
	
	
	@BeforeEach
	void setUp() {
		AppEcommerce.getInstancia().getHistorialDePedidos().clear();
		usuario = mock(Usuario.class);
        observer = mock(PedidoObserver.class);
        suscriptores = new ArrayList<>();
        suscriptores.add(observer);
        item1 = mock(Item.class);
        item2 = mock(Item.class);
        
        direccionDeCasa= new Direccion("Sucre","Ezpeleta","1882");
        
        Dani=new Usuario(43626209,"Daniela Mendez","cbuGenerico","MercadoPago","Visa","danieladelcarmenmendez@gmail.com",direccionDeCasa,Ezpeleta,new EnvioEstandar(),new ArrayList <>());
        
        pedidoDeDani= new Pedido(Dani, new Borrador(pedido), new ArrayList<>(), LocalDate.of(2026, 9, 6), suscriptores);
        
        
        confirmado= new Confirmado(pedido);
        
        pedido= new Pedido(usuario, new Borrador(pedido), new ArrayList<>(), LocalDate.of(2026, 9, 6), suscriptores);
        confirmado= new Confirmado(pedido);
        
        when(item1.precioBaseCalculado()).thenReturn(150.0);
        when(item2.precioBaseCalculado()).thenReturn(250.0);
        
        
        Quilmes= new Sucursal("Sucursal Quilmes");
		Ezpeleta = new Sucursal("Sucursal Ezpeleta");
		cargador = new Producto("Cargador tipo C", "Motorola", "Electronica", "Carga rapida", 10.00, 100.00, 0.0,
				Ezpeleta);
		cable = new Producto("Cable USB-C", "Motorola", "Electronica", "1 metro", 10.00, 200.00, 0.0, Ezpeleta);
		kitCable = new Paquete("Kit Cable", "Cable solo", new ArrayList<>(List.of(cable)),0.10 , "Electronica",
				Ezpeleta);
		kitCableYCargador = new Paquete("Combo Completo", "Cargador y Cable",
				new ArrayList<>(List.of(kitCable, cargador)), 0.0, "Electronica", Ezpeleta);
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
		    assertThrows(ErrorAlCambiarEstadoDePedido.class, () -> {
		       pedido.getEstadoDePedido().enviar();
		    });
		
	}
	@Test
	void testReponerStockDePedido() {
		Map<Sucursal, Integer> stockDePrueba = new HashMap<>();
		stockDePrueba.put(Quilmes, 15);
		stockDePrueba.put(Ezpeleta, 40);
		cable.setDepósito(stockDePrueba);
		cable.setSucursal(Ezpeleta);
		kitCable.setSucursal(Ezpeleta);
		
		
		pedido.getEstadoDePedido().agregarItem(kitCable);
		
		assertEquals(55,cable.getStock());
		assertEquals(40,cable.getStockEnSucursal());
		
		assertEquals(40,kitCable.getStockEnSucursal());
		
		assertEquals(55,kitCable.getStock());
		
		
		pedido.getEstadoDePedido().confirmar();
		assertEquals(54,cable.getStock());
		
		pedido.getEstadoDePedido().cancelar();
		assertEquals(55,kitCable.getStock());
		assertEquals(55,cable.getStock());
		
	}
	@Test
	void testDecrementarStock() {
		Map<Sucursal, Integer> stockDePrueba = new HashMap<>();
		stockDePrueba.put(Quilmes, 15);
		stockDePrueba.put(Ezpeleta, 40);
		cable.setDepósito(stockDePrueba);
		pedido.getEstadoDePedido().agregarItem(kitCable);
		pedido.decrementarStock();
		assertEquals(54,kitCable.getStock());
	}
	@Test
	void testIncrementarStock() {
		Map<Sucursal, Integer> stockDePrueba = new HashMap<>();
		stockDePrueba.put(Quilmes, 15);
		stockDePrueba.put(Ezpeleta, 40);
		cable.setDepósito(stockDePrueba);
		pedido.getEstadoDePedido().agregarItem(kitCable);
		pedido.incrementarStock();
		assertEquals(56,kitCable.getStock());
	}
	@Test
	void testReembolsarCostoDeProductos() {
		pedidoDeDani.setMetodoDeEnvio(new RetiroEnSucursal(Ezpeleta), Ezpeleta);
		kitCable.incrementarStock();
		pedidoDeDani.getEstadoActual().agregarItem(kitCable);
		pedidoDeDani.getEstadoActual().confirmar();
		pedidoDeDani.getEstadoActual().preparar();
		pedidoDeDani.getEstadoActual().cancelar();
		assertEquals(2,pedidoDeDani.getUsuario().getComprobantes().size()); // el de envio y el de costoDePedido
		assertEquals(180.00,Dani.getComprobantes().getFirst().getMonto());
	}
	
	@Test
	void testIdPedido() {
		pedidoDeDani.setId("123");
		assertEquals("123",pedidoDeDani.getId());
		
	}

}
