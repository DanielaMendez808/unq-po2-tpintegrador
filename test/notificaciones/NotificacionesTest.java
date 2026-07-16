package notificaciones;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import gestionDePedido.Cancelado;
import gestionDePedido.Confirmado;
import gestionDePedido.EnPreparacion;
import gestionDePedido.Entregado;
import gestionDePedido.EstadoDePedido;
import gestionDePedido.Pedido;
import gestionDePedido.Usuario;
import pagos.CuponDeDescuento;
import pagos.Factura;

class NotificacionesTest {

    private NotificadorDeEmail notificador;
    private GeneradorDeFactura generador;
    private Fidelizacion fidelizacion;
    private Pedido pedido;
    private Usuario jose;
	
	@BeforeEach
	public void setUp() {
		
		pedido = mock(Pedido.class);
        jose = mock(Usuario.class);
        
        when(pedido.getUsuario()).thenReturn(jose);
        when(jose.getEmail()).thenReturn("test@gmail.com");
        when(pedido.getId()).thenReturn("123");
        notificador = new NotificadorDeEmail();
        generador = new GeneradorDeFactura();
        fidelizacion = new Fidelizacion();
		
	}
	
	@Test
    public void testNotificadorEstadoConfirmadoMail() {
		EstadoDePedido estadoAnterior = new EnPreparacion(pedido);
		EstadoDePedido estadoNuevo = new Confirmado(pedido);
		
		try (MockedStatic<MailSender> mailSender = mockStatic(MailSender.class)) {

	        notificador.actualizar(pedido, estadoAnterior, estadoNuevo);

	        mailSender.verify(() ->
	            MailSender.enviarMail(
	                eq("test@gmail.com"),
	                contains("Confirmado"),
	                contains("EnPreparacion"),
	                isNull()
	            )
	        );
	    }
    }
	
	@Test
    public void testFidelizacionEstadoCanceladoCupon() {
		EstadoDePedido estadoAnterior = new Confirmado(pedido);
	    EstadoDePedido estadoNuevo = new Cancelado(pedido);

	    try (MockedStatic<MailSender> mailSender = mockStatic(MailSender.class)) {

	        fidelizacion.actualizar(pedido, estadoAnterior, estadoNuevo);

	        mailSender.verify(() ->
	            MailSender.enviarMail(
	                eq("test@gmail.com"),
	                eq("Termina tu pedido con este cupón"),
	                contains("Confirmado"),
	                any(CuponDeDescuento.class)
	            )
	        );
	    }
    }
	
	@Test
    public void testGeneradorEstadoEntregadoFactura() {
		EstadoDePedido estadoAnterior = mock(EstadoDePedido.class);
		EstadoDePedido estadoNuevo = new Entregado(pedido);
		
        generador.actualizar(pedido, estadoAnterior, estadoNuevo);

        verify(jose, times(1)).agregarComprobante(any(Factura.class));
    }
	
}

