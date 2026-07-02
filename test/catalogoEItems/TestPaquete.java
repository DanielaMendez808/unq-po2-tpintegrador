package catalogoEItems;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Exceptions.ErrorDeEdicionDePaquete;
import Exceptions.ErrorDeStockInsuficiente;
import Exceptions.ErrorDeStringVacio;
import gestionDePedido.Sucursal;

class TestPaquete {
	private Paquete kitCable;
	private Paquete kitCableYCargador;
	private Producto cargador;
	private Producto cable;
	private Sucursal Ezpeleta;
	private Sucursal Quilmes;
	private Paquete paqueteSinNombre;
	

	@BeforeEach
	public void setUp() {
		
		Quilmes= new Sucursal("Sucursal Quilmes");
		Ezpeleta = new Sucursal("Sucursal Ezpeleta");
		cargador = new Producto("Cargador tipo C", "Motorola", "Electronica", "Carga rapida", 10.00, 100.00, 0.0,
				Ezpeleta);
		cable = new Producto("Cable USB-C", "Motorola", "Electronica", "1 metro", 10.00, 200.00, 0.0, Ezpeleta);
		kitCable = new Paquete("Kit Cable", "Cable solo", new ArrayList<>(List.of(cable)),0.10 , "Electronica",
				Ezpeleta);
		kitCableYCargador = new Paquete("Combo Completo", "Cargador y Cable",
				new ArrayList<>(List.of(kitCable, cargador)), 0.0, "Electronica", Ezpeleta);
		paqueteSinNombre = new Paquete("", "Cable solo", new ArrayList<>(List.of(cable)),0.10 , "Electronica",
				Ezpeleta);
	}

	@Test
	void crearPaqueteConNombreVacio(){
		cable.incrementarStock();
	    assertThrows(ErrorDeStringVacio.class, () -> {
	        paqueteSinNombre.validarQueNoHayStringsVacios();
	    });
	}
	@Test
	void testSetNombre() {
		kitCable.setNombre("kitCableSuperCool");
		assertEquals("kitCableSuperCool",kitCable.getNombre());
	}
	@Test
	void testGetDescripcion() {
		assertEquals("Cable solo",kitCable.getDescripcion());
	}
	@Test 
	void testCrearPaqueteValido() {
		assertDoesNotThrow(() -> {

			new Producto("Cargador tipo C", "Motorola", "Electronica", "de carga Rapida", 1, 100.00, 10.00, Ezpeleta);
		});

	}

	@Test
	void testPaqueteTieneStock() {
		kitCable.incrementarStock();
		assertTrue(kitCable.tieneStock());
	}
	@Test
	void testPaqueteNoTieneStockYFalla() {
	    assertThrows(ErrorDeStockInsuficiente.class, () -> {
	        kitCable.validarQueHayStockDelItem();
	    });
	}
	@Test
	void testPaqueteGetStock() {
		cable.incrementarStock();
		assertEquals(1,kitCable.getStock());
		
	}
	@Test
	void testPaqueteGetStockEnSucursal() {
		Map<Sucursal, Integer> stockDePrueba = new HashMap<>();
	    stockDePrueba.put(Quilmes, 15);
	    stockDePrueba.put(Ezpeleta, 40);
		cable.setStock(stockDePrueba);
		cable.setSucursal(Quilmes);
		kitCable.setSucursal(Quilmes);
		assertEquals(15,kitCable.getStockEnSucursal());
	}
	@Test
	void TestPaqueteValidarQueExisteStockParaArmarPaqueteFalla() {
		assertThrows(ErrorDeStockInsuficiente.class, () -> {
	        kitCable.validarQueExisteStockParaArmarPaquete();
	    });
	}
	@Test
	void TestPaqueteDecrementarStock() {
		Map<Sucursal, Integer> stockDePrueba = new HashMap<>();
	    stockDePrueba.put(Quilmes, 15);
	    stockDePrueba.put(Ezpeleta, 40);
		cable.setStock(stockDePrueba);
		cable.setSucursal(Quilmes);
		kitCable.setSucursal(Quilmes);
		assertEquals(55, cable.getStock());
		kitCable.decrementarStock();
		assertEquals(54,cable.getStock());
	}
	@Test
	void TestAgregarItemAPaqueteQueYaExiste() {
		assertThrows(ErrorDeEdicionDePaquete.class, () -> {
			kitCableYCargador.agregarItemAPaquete(cargador);
	    });
	}
	@Test
	void TestAgregarItemValidoAPaqueteRespectoAPeso() {
		//peso de kit cable= 10
		//peso de cargador =10
		//peso de KitCableYcargador=20
		//precio de KitCable=
		assertEquals(20.00,kitCableYCargador.getPeso());
		kitCableYCargador.agregarItemAPaquete(cable);
		assertEquals(30.00,kitCableYCargador.getPeso());
	}
	@Test
	void TestAgregarItemValidoAPaqueteRespectoAPrecio() {
		//precio de cable= 200
		//precio de kit cable= 180
		//peso de cargador =100
		//peso de KitCableYcargador= 280
		//precio de KitCable
		assertEquals(280.00,kitCableYCargador.precioBaseCalculado());
		kitCableYCargador.agregarItemAPaquete(cable);
		assertEquals(480.00,kitCableYCargador.precioBaseCalculado());
	}
	@Test 
	void TestEliminarUnItemDePaqueteDosVeces() {
		assertEquals(200.00, kitCable.getPrecioInicial());
	    assertEquals(10.00, kitCable.getPeso());
	    kitCable.eliminarItemDePaquete(cable);
	    assertEquals(0.00, kitCable.getPrecioInicial());
	    assertEquals(0.00, kitCable.getPeso());
	    assertThrows(ErrorDeEdicionDePaquete.class, () -> {
	        kitCable.eliminarItemDePaquete(cargador);
	    });
	}
	
	void testPaqueteGetItemsDelPaquete() {
		assertEquals(new ArrayList<>(List.of(kitCable, cargador)),kitCableYCargador.getItemsDelPaquete());
	}
	
		
		
	
}
