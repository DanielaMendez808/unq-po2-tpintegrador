package Busqueda;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import catalogoEItems.Item;
import catalogoEItems.Producto;
import gestionDePedido.Sucursal;

class TestCriterioOR {
	private Criterio siCumple;
	private Criterio noCumple;
	private CriterioOR buscarItemQueCumpleAmbosCriterios;
	private CriterioOR buscarItemQueCumpleUnCriterio;
	private CriterioOR buscarItemQueCumpleNingunCriterio;
	private Item item;
	private CriterioOR buscarQueTengaNombreCargadorODisponible;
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
		  
		
		buscarQueTengaNombreCargadorODisponible= new CriterioOR(nombreCargador,disponible);
		
		
		item=mock(Item.class);
		
		siCumple= mock(Criterio.class);
		when(siCumple.cumple(item)).thenReturn(true);

		noCumple= mock(Criterio.class);
		when(noCumple.cumple(item)).thenReturn(false);
		buscarItemQueCumpleAmbosCriterios = new CriterioOR(siCumple,siCumple);
		buscarItemQueCumpleUnCriterio= new CriterioOR(noCumple,siCumple);
		buscarItemQueCumpleNingunCriterio=new CriterioOR(noCumple,noCumple);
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
		assertTrue(buscarItemQueCumpleUnCriterio.cumple(item));
	}
	@Test
	void testGetCriterio1() {
		assertEquals(nombreCargador,buscarQueTengaNombreCargadorODisponible.getCriterio1());
	}
	@Test
	void testGetCriterio2() {
		assertEquals(disponible,buscarQueTengaNombreCargadorODisponible.getCriterio2());
	}



}
