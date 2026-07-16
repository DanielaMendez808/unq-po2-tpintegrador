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
	Pedido pedidoDeDaniConEnvioExpress;
	EnvioExpress metodoDeEnvioConCosto;
	EstadoDePedido confirmado;
	Usuario DaniConEnvioExpress;
	private Paquete kitCable;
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
        
        
        metodoDeEnvioConCosto= new EnvioExpress((10f),100);
        
        
	
        Quilmes= new Sucursal("Sucursal Quilmes");
        Ezpeleta = new Sucursal("Sucursal Ezpeleta");
        cargador = new Producto("Cargador tipo C", "Motorola", "Electronica", "Carga rapida", 10.00, 100.00, 0.0,
			Ezpeleta);
        cable = new Producto("Cable USB-C", "Motorola", "Electronica", "1 metro", 10.00, 200.00, 0.0, Ezpeleta);
        kitCable = new Paquete("Kit Cable", "Cable solo", new ArrayList<>(List.of(cable)),0.10 , "Electronica",
			Ezpeleta);
        
        direccionDeCasa= new Direccion("Sucre","Ezpeleta","1882");
        
        Dani=new Usuario(43626209,"Daniela Mendez","cbuGenerico","MercadoPago","Visa","danieladelcarmenmendez@gmail.com",direccionDeCasa,Ezpeleta,new EnvioEstandar());
        DaniConEnvioExpress =new Usuario(43626209,"Daniela Mendez","cbuGenerico","MercadoPago","Visa","danieladelcarmenmendez@gmail.com",direccionDeCasa,Ezpeleta,metodoDeEnvioConCosto);
        
        pedidoDeDani= new Pedido(Dani, LocalDate.of(2026, 9, 6));
        
        pedidoDeDaniConEnvioExpress= new Pedido(DaniConEnvioExpress, LocalDate.of(2026, 9, 6));
        
        pedido= new Pedido(usuario, LocalDate.of(2026, 9, 6));
        confirmado = pedido.getConfirmado();
        
        when(item1.precioBaseCalculado()).thenReturn(150.0);
        when(item2.precioBaseCalculado()).thenReturn(250.0);
        
	}

	@Test
	void TestCreoUnPedidoYSeAgregaAApp() {
        Pedido pedido = new Pedido(usuario, LocalDate.of(2026, 9, 6));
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
		       pedido.getEstadoActual().enviar();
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
		
		
		pedido.getEstadoActual().agregarItem(kitCable);
		
		assertEquals(55,cable.getStock());
		assertEquals(40,cable.getStockEnSucursal());
		
		assertEquals(40,kitCable.getStockEnSucursal());
		
		assertEquals(55,kitCable.getStock());
		
		
		pedido.getEstadoActual().confirmar();
		assertEquals(54,cable.getStock());
		
		pedido.getEstadoActual().cancelar();
		assertEquals(55,kitCable.getStock());
		assertEquals(55,cable.getStock());
		
	}
	@Test
	void testDecrementarStock() {
		Map<Sucursal, Integer> stockDePrueba = new HashMap<>();
		stockDePrueba.put(Quilmes, 15);
		stockDePrueba.put(Ezpeleta, 40);
		cable.setDepósito(stockDePrueba);
		pedido.getEstadoActual().agregarItem(kitCable);
		pedido.decrementarStock();
		assertEquals(54,kitCable.getStock());
	}
	@Test
	void testIncrementarStock() {
		Map<Sucursal, Integer> stockDePrueba = new HashMap<>();
		stockDePrueba.put(Quilmes, 15);
		stockDePrueba.put(Ezpeleta, 40);
		cable.setDepósito(stockDePrueba);
		pedido.getEstadoActual().agregarItem(kitCable);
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
		assertEquals(180.00,Dani.getComprobantes().get(1).getMonto());
	}
	
	@Test
	void testIdPedido() {
		pedidoDeDani.setId("123");
		assertEquals("123",pedidoDeDani.getId());
		
	}
	
	@Test
	void testReembolsarCostoDeEnvio(){
		kitCable.incrementarStock();
		pedidoDeDaniConEnvioExpress.getEstadoActual().agregarItem(kitCable);
		pedidoDeDaniConEnvioExpress.getEstadoActual().confirmar();
		pedidoDeDaniConEnvioExpress.getEstadoActual().preparar();
		pedidoDeDaniConEnvioExpress.getEstadoActual().cancelar();
		
		assertEquals(118,DaniConEnvioExpress.getComprobantes().get(0).getMonto());
		
	}
	@Test
	void testValidarQueElItemEstaEnElCarrito() {
		// el pedido comienza vacio y despues le pregunto si tiene cargador
		assertThrows(ErrorAlCambiarEstadoDePedido.class, () -> {
		       pedido.validarQueElItemEstaEnElCarrito(cargador);
		    });
	}
	@Test
	void testGetMetodoDeEnvio() {
		assertEquals(metodoDeEnvioConCosto,DaniConEnvioExpress.getEnvioPreferido());
	}
	@Test
	void testGetSucursalDePedido() {
		assertEquals(
				Ezpeleta.getNombreSucursal(),
				DaniConEnvioExpress.getSucursalPreferida().getNombreSucursal());
	}
	@Test
	void testGetFechaDePedido() {
		assertEquals(LocalDate.of(2026, 9, 6),pedidoDeDani.getFecha());
	}
	void testSetFechaDelPedido() {
		pedidoDeDani.setFecha(LocalDate.of(2026, 7, 2));
		assertEquals(LocalDate.of(2026, 7, 2),pedidoDeDani.getFecha());
	}
	
	@Test
	void testAgregarSuscriptor() {
	    int cantidadInicial = pedido.getSuscriptores().size();
	    assertEquals(3, pedido.getSuscriptores().size());

	    pedido.agregarSuscriptor(confirmado, observer);

	    assertTrue(pedido.getSuscriptores().contains(observer));
	    assertEquals(cantidadInicial + 1, pedido.getSuscriptores().size());
	}
	
	@Test
	void testEliminarSuscriptor() {
	    pedido.agregarSuscriptor(confirmado, observer);

	    pedido.eliminarSuscriptor(confirmado, observer);

	    assertFalse(pedido.getSuscriptores().contains(observer));
	}
	
	@Test
	void testGetSuscriptores() {
	    PedidoObserver observer2 = mock(PedidoObserver.class);

	    pedido.agregarSuscriptor(confirmado, observer);
	    pedido.agregarSuscriptor(pedido.getEntregado(), observer2);

	    assertTrue(pedido.getSuscriptores().contains(observer));
	    assertTrue(pedido.getSuscriptores().contains(observer2));
	}
	
	@Test
	void testAgregarSuscriptorDobleEnSet() {
	    int cantidadInicial = pedido.getSuscriptores().size();

	    pedido.agregarSuscriptor(confirmado, observer);
	    pedido.agregarSuscriptor(confirmado, observer);

	    assertEquals(cantidadInicial + 1, pedido.getSuscriptores().size());
	}

}
