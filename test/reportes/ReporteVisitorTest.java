package reportes;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import catalogoEItems.Item;

class ReporteVisitorTest {

	private ReporteDeProductosMasVendidos reporte;
	private Item item;
	private Item item2;
	private ItemVendido itemVendido;
	private ItemVendido itemVendido2;
	private CSVVisitor CSV;
	private HTMLVisitor HTML;
	private TextoPlanoVisitor texto;

    @BeforeEach
    void setUp() {
    	
    	reporte = mock(ReporteDeProductosMasVendidos.class);
        when(reporte.getDesde()).thenReturn(LocalDate.of(2026, 1, 1));
        when(reporte.getHasta()).thenReturn(LocalDate.of(2026, 1, 20));
    	
    	item = mock(Item.class);
    	when(item.getNombre()).thenReturn("Mouse");
        when(item.precioBaseCalculado()).thenReturn(2000.00);
        itemVendido = new ItemVendido(item);
        
        item2 = mock(Item.class);
    	when(item2.getNombre()).thenReturn("Teclado");
        when(item2.precioBaseCalculado()).thenReturn(3000.99);
        itemVendido2 = new ItemVendido(item2);
        
        when(reporte.ordenarProductosMasVendidos()).thenReturn(Arrays.asList(itemVendido, itemVendido2));
        
        CSV = new CSVVisitor();
        HTML = new HTMLVisitor();
        texto = new TextoPlanoVisitor();
        
    }
    
    @Test
    void testCSSVisitor() {
    	CSV.visit(reporte);
    	
    	String resultado = CSV.getCSV();
    	
    	assertTrue(resultado.contains("Item; Cantidad; Precio Promedio"));
        assertTrue(resultado.contains("Mouse;1;2000,00"));
        assertTrue(resultado.contains("Teclado;1;3000,99"));
    }
    
    @Test
    void testHTMLVisitor() {
    	HTML.visit(reporte);
    	
    	String resultado = HTML.getHTML();
    	
    	assertTrue(resultado.contains("<h2>Reporte de Productos Más Vendidos</h2>"));
    	assertTrue(resultado.contains("<p>Periodo: 2026-01-01 / 2026-01-20</p>"));
        assertTrue(resultado.contains("<table>"));
        assertTrue(resultado.contains("Mouse"));
    }
    
    @Test
    void testTextoPlanoVisitor() {
    	texto.visit(reporte);
    	
    	String resultado = texto.getTextoPlano();
    	
    	assertTrue(resultado.contains("Reporte de Productos Más Vendidos"));
    	assertTrue(resultado.contains("Periodo: 2026-01-01 / 2026-01-20"));
        assertTrue(resultado.contains("Mouse"));
    }
    
}
