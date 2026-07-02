package pagos;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ComprobanteTest {

	private ComprobanteDeTransferencia transferencia;
	private CuponDeDescuento descuento;
	private CuponDePago pagoTarjeta;
	private Factura factura;
	private NotaDeCredito nota;
	private String cbu;
	private String codigo;
	private double monto;
	private LocalDate fecha;
	private double porcentaje;

    @BeforeEach
    void setUp() {
    	
    	cbu = "00000000004124";
    	codigo = "999";
    	monto = 15000.50;
    	fecha = LocalDate.of(2026, 4, 14);
    	porcentaje = 20.00;
    	
    	transferencia = new ComprobanteDeTransferencia(cbu, codigo, monto, fecha);
    	descuento = new CuponDeDescuento(codigo, porcentaje);
    	pagoTarjeta = new CuponDePago(codigo, monto);
    	factura = new Factura(codigo, monto);
    	nota = new NotaDeCredito(codigo, monto);
        
    }
    
    @Test
    void testComprobanteDeTransferencia() {
    	assertEquals("Operación N°-999", transferencia.getCodigoTransaccion());
        assertEquals(15000.50, transferencia.getMonto(), 15000.50);
        assertEquals(cbu, transferencia.getCbu());
        assertEquals(fecha, transferencia.getFecha());
    }
    
    @Test
    void testCuponDeDescuento() {
    	assertEquals("Cupón de descuento N°-999", descuento.getCodigoTransaccion());
        assertEquals(20.00, descuento.getMonto());
    }
    
    @Test
    void testCuponDePago() {
    	assertEquals("Cupón de Pago N°-999", pagoTarjeta.getCodigoTransaccion());
        assertEquals(15000.50, pagoTarjeta.getMonto());
    }
    
    @Test
    void testFactura() {
    	assertEquals("Factura N°-999", factura.getCodigoTransaccion());
        assertEquals(15000.50, factura.getMonto(), 15000.50);
    }
    
    @Test
    void testNotaDeCredito() {
    	assertEquals("Nota de Crédito N°-999", nota.getCodigoTransaccion());
        assertEquals(15000.50, nota.getMonto(), 15000.50);
    }

}
