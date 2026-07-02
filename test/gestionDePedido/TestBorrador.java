package gestionDePedido;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import catalogoEItems.Producto;

class TestBorrador {
	Usuario Dani;
	Direccion direccionDeCasa;
	Sucursal Ezpeleta;
	Producto cargador;
	Producto cable;
	Pedido pedidoDeDani;
	
	@BeforeEach
	void setUp() {
		Ezpeleta = new Sucursal("Sucursal Ezpeleta");
		direccionDeCasa= new Direccion("Sucre","Ezpeleta","1882");
		Dani=new Usuario(43626209,"Daniela Mendez","cbuGenerico","MercadoPago","Visa","danieladelcarmenmendez@gmail.com",direccionDeCasa,Ezpeleta,new EnvioEstandar());
		cargador = new Producto("Cargador tipo C", "Motorola", "Electronica", "Carga rapida", 10.00, 100.00, 0.0,
				Ezpeleta);
		cable = new Producto("Cable USB-C", "Motorola", "Electronica", "1 metro", 10.00, 200.00, 0.0, Ezpeleta);
		// pedidoDeDani= new Pedido(Dani, new Borrador(pedidoDeDani), new ArrayList<>(), LocalDate.of(2026, 9, 6), suscriptores);
	}
	@Test
	void testPasarDeBorradorACancelado() {
		
	}
	

}
