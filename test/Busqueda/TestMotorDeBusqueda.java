package Busqueda;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import catalogoEItems.AppEcommerce;
import catalogoEItems.Item;
import catalogoEItems.Paquete;
import catalogoEItems.Producto;
import gestionDePedido.Sucursal;

class TestMotorDeBusqueda {
	//(Electrónica AND disponible) OR (Nombre contiene "oferta");
	CriterioAND criterioEsDeCategoriaElectronicaYEstaDisponible;
	CriterioOR EsDeCategoriaElectronicaYEstaDisponibleOEnElNombreTieneOferta;
	CriterioNombre criterioTieneOfertaEnElNombre;
	CriterioCategoria criterioEsDeCategoriaElectronica;
	CriterioDisponibilidad criterioEstaDisponible;
	Item cargador;
	Item teclado;
	AppEcommerce app;
	Producto cable;
	Paquete kitCable;
	Producto mouse;
	Sucursal Ezpeleta;
	MotorDeBusqueda motor;
	
	
	@BeforeEach
	void setUp(){
		cargador= mock(Item.class);
		app = AppEcommerce.getInstancia();
		app.getCatalogo().clear();
		motor= new MotorDeBusqueda();
		Ezpeleta = new Sucursal("Sucursal Ezpeleta");
		mouse = new Producto("Mouse Inalambrico", "Logitech", "Electronica", "Carga rapida", 10.00, 100.00, 0.0,
				Ezpeleta);
	    cable = new Producto("Cable USB-C", "Motorola", "Electronica", "1 metro", 10.00, 200.00, 0.0, Ezpeleta);
	    kitCable = new Paquete("Kit Cable", "Cable solo", new ArrayList<>(List.of(cable)),0.10 , "Electronica",
				Ezpeleta);
	    
	

	criterioTieneOfertaEnElNombre= new CriterioNombre("OFERTA");
	criterioEsDeCategoriaElectronica= new CriterioCategoria("electronica");
	criterioEstaDisponible= new CriterioDisponibilidad();
	
	criterioEsDeCategoriaElectronicaYEstaDisponible= 
			new CriterioAND (criterioEsDeCategoriaElectronica,criterioEstaDisponible);
	EsDeCategoriaElectronicaYEstaDisponibleOEnElNombreTieneOferta= 
			new CriterioOR(criterioEsDeCategoriaElectronicaYEstaDisponible,criterioTieneOfertaEnElNombre);
		
	}
	@Test
	void TestItemCumpleTodosLosRequisitos() {
		when(cargador.getCategoria()).thenReturn("Electronica");
		when(cargador.getStock()).thenReturn(5);
		when(cargador.getNombre()).thenReturn("Cargador en oferta");
		assertTrue(EsDeCategoriaElectronicaYEstaDisponibleOEnElNombreTieneOferta.cumple(cargador));
	}
	@Test
	void TestItemNoEsDeCategoriaElectronica() {
		when(cargador.getCategoria()).thenReturn("Cargadores");
		when(cargador.getStock()).thenReturn(5);
		when(cargador.getNombre()).thenReturn("Cargador en oferta");
		assertTrue(EsDeCategoriaElectronicaYEstaDisponibleOEnElNombreTieneOferta.cumple(cargador));
	}
	@Test
	void TestItemNoTieneOfertaEnElNombrePeroIgualLoEncuentra() {
		when(cargador.getCategoria()).thenReturn("Electronica");
		when(cargador.getStock()).thenReturn(5);
		when(cargador.getNombre()).thenReturn("Cargador");
		assertTrue(EsDeCategoriaElectronicaYEstaDisponibleOEnElNombreTieneOferta.cumple(cargador));
	}
	@Test
	void TestNoEsDeLaCategoriaPedidaYNoEstaEnOferta() {
		when(cargador.getCategoria()).thenReturn("Cargadores");
		when(cargador.getStock()).thenReturn(5);
		when(cargador.getNombre()).thenReturn("Cargador");
		assertFalse(EsDeCategoriaElectronicaYEstaDisponibleOEnElNombreTieneOferta.cumple(cargador));
	}
	@Test
	void TestItemNoCumpleConNingunaCategoria() {
		when(cargador.getCategoria()).thenReturn("Cargadores");
		when(cargador.getStock()).thenReturn(0);
		when(cargador.getNombre()).thenReturn("Cargador");
		assertFalse(EsDeCategoriaElectronicaYEstaDisponibleOEnElNombreTieneOferta.cumple(cargador));
	}

	@Test
	void TestBuscarEnMotorEcommerce() {
		assertTrue(app.getCatalogo().contains(cable));
	}
	@Test
	void TestBuscarCargador() {
		motor.buscar(EsDeCategoriaElectronicaYEstaDisponibleOEnElNombreTieneOferta);
		
	}

}
