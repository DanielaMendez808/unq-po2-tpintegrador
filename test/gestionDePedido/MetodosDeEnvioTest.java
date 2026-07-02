package gestionDePedido;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import catalogoEItems.Item;

class MetodosDeEnvioTest {
	
	private Pedido pedido;
	private Pedido pedidoSinStock;
	Sucursal sucursal;
	EnvioEstandar estandar;
	EnvioExpress express;
	RetiroEnSucursal retiro;
	Item item1;
	Item item2;
	Item item3;

    @BeforeEach
    void setUp() {
    	
		pedido = mock(Pedido.class);
		pedidoSinStock = mock(Pedido.class);
		sucursal = mock(Sucursal.class);
		estandar = new EnvioEstandar();
		express = new EnvioExpress(20.0f, 2000.0f);
		retiro = new RetiroEnSucursal(sucursal);
		
		item1 = mock(Item.class);
		item2 = mock(Item.class);
		item3 = mock(Item.class);
		when(item1.getStockEnSucursal()).thenReturn(5);
        when(item2.getStockEnSucursal()).thenReturn(2);
        when(item2.getStockEnSucursal()).thenReturn(3);
        when(pedido.getCarrito()).thenReturn(Arrays.asList(item1, item2));
        when(pedidoSinStock.getCarrito()).thenReturn(Arrays.asList(item1, item2, item3));
       
    }
    
    @Test
    void testEnvioEstandarDias() {
    	int dias = estandar.diasEstimados(pedido);

    	assertEquals(7, dias);
    }
    
    @Test
    void testEnvioExpressDias() {
    	int dias = express.diasEstimados(pedido);

    	assertEquals(1, dias);
    }
    
    @Test
    void testRetiroDiasConStock() {
    	int dias = retiro.diasEstimados(pedido);

    	assertEquals(0, dias);
    }
    
    @Test
    void testRetiroDiasSinStock() {
    	int dias = retiro.diasEstimados(pedidoSinStock);

    	assertEquals(3, dias);
    }
    
    @Test
    void testRetiroCosto() {
    	float costo = retiro.calcularCosto(pedido);

    	assertEquals(0, costo);
    }
    
    @Test
    void testGetSucursal() {
    	Sucursal sucursalElegida = retiro.getSucursal();
        
        assertEquals(sucursal, sucursalElegida);
    }
    
    @Test
    void testGetTipoEstandar() {
        TipoDeMetodo tipo = estandar.getTipo();
        
        assertEquals(TipoDeMetodo.ESTANDAR, tipo);
    }
    
    @Test
    void testGetTipoRetiro() {
        TipoDeMetodo tipo = retiro.getTipo();
        
        assertEquals(TipoDeMetodo.RETIRO, tipo);
    }
    
}