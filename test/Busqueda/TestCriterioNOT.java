package Busqueda;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import catalogoEItems.Item;
import catalogoEItems.Producto;
import gestionDePedido.Sucursal;

class TestCriterioNOT {
	private Criterio siCumple;
	private Criterio noCumple;
	private CriterioNOT buscarItemQueCumpleElCriterio;
	private CriterioNOT buscarItemQueNoCumpleElCriterio;
	private Item item;
	private CriterioNOT buscarQueNoTengaDisponibilidad;
	private Producto cargador;
	private Sucursal Ezpeleta;
	private CriterioNombre nombreCargador;
	private CriterioDisponibilidad disponible;
	
	@BeforeEach
	public void setUp() {
		

		Ezpeleta = new Sucursal("Sucursal Ezpeleta");
		cargador = new Producto("Cargador tipo C", "Motorola", "Electronica", "Carga rapida", 10.00, 100.00, 0.0,
				Ezpeleta);
		
		nombreCargador= new CriterioNombre("cargador");
		disponible = new CriterioDisponibilidad();
		  
		
		buscarQueNoTengaDisponibilidad= new CriterioNOT(disponible);
		
		
		
		item=mock(Item.class);
		
		siCumple= mock(Criterio.class);
		when(siCumple.cumple(item)).thenReturn(true);

		noCumple= mock(Criterio.class);
		when(noCumple.cumple(item)).thenReturn(false);
		
		buscarItemQueNoCumpleElCriterio = new CriterioNOT(noCumple);
		buscarItemQueCumpleElCriterio = new CriterioNOT(siCumple);

	}
	@Test
	void testItemCumpleElCriterio() {
		assertFalse(buscarItemQueCumpleElCriterio.cumple(item));
	
	}
	@Test
	void testItemNoCumpleElCriterio() {
		assertTrue(buscarItemQueNoCumpleElCriterio.cumple(item));
	}
	void testGetCriterio() {
		assertEquals(disponible,buscarQueNoTengaDisponibilidad.getCriterio());
	}


}
