package catalogoEItems;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Exceptions.ErrorDeStockInsuficiente;
import Exceptions.ErrorDeStringVacio;
import gestionDePedido.Sucursal;

class TestPaquete {
	private Paquete kitCable;
	private Paquete kitCargaYCargador;
	private Producto cargador;
	private Producto cable;
	private Sucursal Ezpeleta;

	@BeforeEach
	public void setUp() {
		Ezpeleta = new Sucursal("Sucursal Ezpeleta");
		cargador = new Producto("Cargador tipo C", "Motorola", "Electronica", "Carga rapida", 1.0, 100.00, 0.0,
				Ezpeleta);
		cable = new Producto("Cable USB-C", "Motorola", "Electronica", "1 metro", 0.5, 200.00, 0.0, Ezpeleta);
		kitCable = new Paquete("Kit Cable", "Cable solo", new ArrayList<>(List.of(cable)), 0.0, "Electronica",
				Ezpeleta);
		kitCargaYCargador = new Paquete("Combo Completo", "Cargador y Cable",
				new ArrayList<>(List.of(kitCable, cargador)), 0.0, "Electronica", Ezpeleta);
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
}
