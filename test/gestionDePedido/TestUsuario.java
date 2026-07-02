package gestionDePedido;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestUsuario {
	Usuario Dani;
	Direccion direccionDeCasa;
	Sucursal Ezpeleta;
	
	@BeforeEach
	void setUp() {
		Ezpeleta = new Sucursal("Sucursal Ezpeleta");
		direccionDeCasa= new Direccion("Sucre","Ezpeleta","1882");
		Dani=new Usuario(43626209,"Daniela Mendez","cbuGenerico","MercadoPago","Visa","danieladelcarmenmendez@gmail.com",direccionDeCasa,Ezpeleta,new EnvioEstandar());
	}
	@Test
	void testUsuarioGetDNI() {
		assertEquals(43626209,Dani.getDNI());
	}
	@Test
	void testUsuarioGetNombre() {
		assertEquals("Daniela Mendez",Dani.getNombre());
	}
	@Test
	void testUsuarioGetTarjeta() {
		assertEquals("Visa",Dani.getTarjeta());
	}
	@Test
	void testUsuarioGetCBU() {
		assertEquals("cbuGenerico",Dani.getCbu());
	}
	@Test
	void testUsuarioGetBilleteraVirtual() {
		assertEquals("MercadoPago",Dani.getBilleteraVirtual());
	}
	@Test
	void testUsuarioGetEmail() {
		assertEquals("danieladelcarmenmendez@gmail.com",Dani.getEmail());
	}
}
