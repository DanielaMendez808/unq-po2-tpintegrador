package Busqueda;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import catalogoEItems.Item;
import catalogoEItems.Producto;
import gestionDePedido.Sucursal;

class TestCategoriaAND {
	private Criterio siCumple;
	private Criterio noCumple;
	private CriterioAND buscarItemQueCumpleAmbosCriterios;
	private CriterioAND buscarItemQueCumpleUnCriterio;
	private CriterioAND buscarItemQueCumpleNingunCriterio;
	private Item item;
	private CriterioAND buscarQueTengaNombreCargadorYDisponible;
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
		  
		
		buscarQueTengaNombreCargadorYDisponible= new CriterioAND(nombreCargador,disponible);
		item=mock(Item.class);
		
		siCumple= mock(Criterio.class);
		when(siCumple.cumple(item)).thenReturn(true);

		noCumple= mock(Criterio.class);
		when(noCumple.cumple(item)).thenReturn(false);
		buscarItemQueCumpleAmbosCriterios = new CriterioAND(siCumple,siCumple);
		buscarItemQueCumpleUnCriterio= new CriterioAND(noCumple,siCumple);
		buscarItemQueCumpleNingunCriterio=new CriterioAND(noCumple,noCumple);
	}
	@Test
	void testItemCumpleAmbosCriterios() {
		assertTrue(buscarItemQueCumpleAmbosCriterios.cumple(item));
	
	}
	@Test
	void testNoCumpleNingunCriterio() {
		assertFalse(buscarItemQueCumpleNingunCriterio.cumple(item));
	
	}
	@Test
	void testCumpleUnCriterio() {
		assertFalse(buscarItemQueCumpleUnCriterio.cumple(item));
	}
	@Test
	void testGetCriterio1() {
		assertEquals(nombreCargador,buscarQueTengaNombreCargadorYDisponible.getCriterio1());
	}
	@Test
	void testGetCriterio2() {
		assertEquals(disponible,buscarQueTengaNombreCargadorYDisponible.getCriterio2());
	}


}
