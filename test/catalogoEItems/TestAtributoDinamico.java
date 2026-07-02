package catalogoEItems;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestAtributoDinamico {
	private AtributoDinamico voltaje;
	private AtributoDinamico voltaje2;
	
	@BeforeEach
	void setUp() {

		voltaje= new AtributoDinamico("voltaje","10");
		voltaje2= new AtributoDinamico("voltaje","10");

	}
	@Test
	void testEquals() {
		assertEquals(true, voltaje.equals(voltaje2));
	}

}
