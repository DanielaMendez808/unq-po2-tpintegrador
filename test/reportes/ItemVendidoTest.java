package reportes;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import catalogoEItems.Item;

class ItemVendidoTest {

	private Item item;
	private ItemVendido itemVendido;

    @BeforeEach
    void setUp() {
    	
    	item = mock(Item.class);
    	when(item.getNombre()).thenReturn("Mouse");
        when(item.precioBaseCalculado()).thenReturn(2000.00);
        
        itemVendido = new ItemVendido(item);
        
    }
    
    @Test
    void testItemVendido() {
    	assertEquals("Mouse", itemVendido.getNombre());
        assertEquals(1, itemVendido.getCantUnidades());
        assertEquals(2000.00, itemVendido.getRecaudación());
        assertEquals(2000.00, itemVendido.getPrecioPromedio());
    }
    
    @Test
    void testCantidadYPrecio() {
    	itemVendido.acumularVenta(item);
    	assertEquals(2, itemVendido.getCantUnidades());
    	assertEquals(4000.00, itemVendido.getRecaudación());
    	assertEquals(2000.00, itemVendido.getPrecioPromedio());
    }

}
