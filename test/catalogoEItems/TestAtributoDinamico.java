package catalogoEItems;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestAtributoDinamico {
	private AtributoDinamico voltaje;
	private AtributoDinamico voltaje2;
	private AtributoDinamico peso;
	private AtributoDinamico atributoDinamicoConStringVacio;
	
	@BeforeEach
	void setUp() {
		peso= new AtributoDinamico("peso","30");
		voltaje= new AtributoDinamico("voltaje","10");
		voltaje2= new AtributoDinamico("voltaje","10");
		atributoDinamicoConStringVacio= new AtributoDinamico("","20");
	}
	@Test
	void testEquals() {
		assertEquals(true, voltaje.equals(voltaje2));
	}

}
