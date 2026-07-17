package notificaciones;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;


import gestionDePedido.Borrador;
import gestionDePedido.Direccion;
import gestionDePedido.EnvioEstandar;
import gestionDePedido.EstadoDePedido;
import gestionDePedido.GestorDeCambiosGDA;
import gestionDePedido.Pedido;
import gestionDePedido.Sucursal;
import gestionDePedido.Usuario;
import pagos.CuponDeDescuento;

class NotificacionesTest {

	private MailSender mailSender;
    private NotificadorDeEmail notificador;
    private GeneradorDeFactura generador;
    private Fidelizacion fidelizacion;
    private Pedido pedido;
    private Usuario jose;
    private Sucursal Ezpeleta;
    Direccion direccionDeCasa;
    Usuario Dani;
    List<PedidoObserver> suscriptores;
    Pedido pedidoDeDani;

    
	
	@BeforeEach
	public void setUp() {
		
		mailSender = mock(MailSender.class);

		GestorDeCambiosGDA.getInstancia().setMailSender(mailSender);
	suscriptores = new ArrayList<>();
    suscriptores.add(notificador);
	Ezpeleta = new Sucursal("Sucursal Ezpeleta");
	direccionDeCasa= new Direccion("Sucre","Ezpeleta","1882");
	Dani=new Usuario(43626209,"Daniela Mendez","cbuGenerico","MercadoPago","Visa","danieladelcarmenmendez@gmail.com",direccionDeCasa,Ezpeleta,new EnvioEstandar());
	pedidoDeDani= new Pedido(Dani, new Borrador(pedidoDeDani), new ArrayList<>(), LocalDate.of(2026, 9, 6), suscriptores);

	}
	
	
	@Test
	public void testPedidoSeConfirmaYNotificadorMandaMail() {
		pedidoDeDani.getEstadoActual().confirmar();
		pedidoDeDani.getEstadoActual().preparar();
		pedidoDeDani.getEstadoActual().cancelar();
		verify(mailSender, times(1)).enviarMail(
            eq("danieladelcarmenmendez@gmail.com"),           
            eq("Termina tu pedido con este cupón"), 
            argThat(body -> body.contains("En Preparacion") && body.contains("Cancelado")),
            any(CuponDeDescuento.class)         
        );
	}
	
	
	@Test
    public void testGeneradorEstadoCanceladoSinComprobante() {
		GestorDeCambiosGDA.getInstancia().setMailSender(mailSender);

        pedidoDeDani.getEstadoActual().cancelar(); 
        assertTrue(pedidoDeDani.getUsuario().getComprobantes().isEmpty());
        
      
	
	}

	@Test
    public void testGeneradorEstadoEntregadoFactura() {
        pedidoDeDani.getEstadoActual().confirmar();
        pedidoDeDani.getEstadoActual().preparar();
        pedidoDeDani.getEstadoActual().enviar();
        assertTrue(pedidoDeDani.getUsuario().getComprobantes().isEmpty());
        
    }


}
	
	



