package notificaciones;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import catalogoEItems.Producto;
import gestionDePedido.Borrador;
import gestionDePedido.Direccion;
import gestionDePedido.EnvioEstandar;
import gestionDePedido.EstadoDePedido;
import gestionDePedido.Pedido;
import gestionDePedido.Sucursal;
import gestionDePedido.TipoDeEstado;
import gestionDePedido.Usuario;
import pagos.CuponDeDescuento;
import pagos.Factura;

class NotificacionesTest {

	private MailSender mailSender;
    private NotificadorDeEmail notificador;
    private GeneradorDeFactura generador;
    private Fidelizacion fidelizacion;
    private Pedido pedido;
    private Usuario jose;
    private EstadoDePedido estadoAnterior;
    private Sucursal Ezpeleta;
    Direccion direccionDeCasa;
    Usuario Dani;
    List<PedidoObserver> suscriptores;
    Pedido pedidoDeDani;

    
	
	@BeforeEach
	public void setUp() {
		
		mailSender = mock(MailSender.class);
		pedido = mock(Pedido.class);
        jose = mock(Usuario.class);
        estadoAnterior = mock(EstadoDePedido.class);
        
        when(pedido.getUsuario()).thenReturn(jose);
        when(jose.getEmail()).thenReturn("test@gmail.com");
        when(pedido.getId()).thenReturn("123");
        notificador = new NotificadorDeEmail(mailSender);
        generador = new GeneradorDeFactura();
        fidelizacion = new Fidelizacion(mailSender);
		
	
	suscriptores = new ArrayList<>();
    suscriptores.add(notificador);
	Ezpeleta = new Sucursal("Sucursal Ezpeleta");
	direccionDeCasa= new Direccion("Sucre","Ezpeleta","1882");
	Dani=new Usuario(43626209,"Daniela Mendez","cbuGenerico","MercadoPago","Visa","danieladelcarmenmendez@gmail.com",direccionDeCasa,Ezpeleta,new EnvioEstandar());
	pedidoDeDani= new Pedido(Dani, new Borrador(pedidoDeDani), new ArrayList<>(), LocalDate.of(2026, 9, 6), suscriptores);

	}
	
	@Test
	public void testPedidoSeConfirmaYNotificadorMandaMail() {
		//lo confirmo porque ya lo cree con estado borrador
		// confirmar gatilla el setEstado del pedido
		// el setEstado cambia el estado actual del pedido y gatilla notificar
		//notificar gatilla el actualizar del estado Confirmar para todos los suscriptores
		//actualizar manda a cada suscriptor el metodo "hagoAlgoCuandoElPedidoSeConfirma"
		//como en PedidoObserver ese metodo esta sin definir, solo las clases que hereden PedidoObserver y le hagan override, van a "notificarse" de cuando el pedido se actualizo.
		pedidoDeDani.getEstadoActual().confirmar();
		verify(mailSender, times(1)).enviarMail(
            eq("danieladelcarmenmendez@gmail.com"),
	            anyString(),
	            anyString(),
	            isNull());
	
	}
	
	
//	@Test
//    public void testNotificadorEstadoConfirmadoMail() {
//        EstadoDePedido estadoNuevo = mock(EstadoDePedido.class);
//        when(estadoNuevo.getTipo()).thenReturn(TipoDeEstado.CONFIRMADO);
//        when(estadoAnterior.getTipo()).thenReturn(TipoDeEstado.ENPREPARACION);
//
//        notificador.actualizar(pedido, estadoAnterior, estadoNuevo);
//
//        verify(mailSender, times(1)).enviarMail(
//            eq("test@gmail.com"),
//            contains("CONFIRMADO"),
//            contains("ENPREPARACION"),
//            isNull());
//    }
	
	
	/*
	@Test
    public void testNotificadorEstadoConfirmadoMail() {
        EstadoDePedido estadoNuevo = mock(EstadoDePedido.class);
        when(estadoNuevo.getTipo()).thenReturn(TipoDeEstado.CONFIRMADO);
        when(estadoAnterior.getTipo()).thenReturn(TipoDeEstado.ENPREPARACION);

        notificador.actualizar(pedido, estadoAnterior, estadoNuevo);

        verify(mailSender, times(1)).enviarMail(
            eq("test@gmail.com"),
            contains("CONFIRMADO"),
            contains("ENPREPARACION"),
            isNull());
    }
	
	@Test
    public void testNotificadorEstadoCanceladoSinMail() {
        EstadoDePedido estadoNuevo = mock(EstadoDePedido.class);
        when(estadoNuevo.getTipo()).thenReturn(TipoDeEstado.CANCELADO);
        
        notificador.actualizar(pedido, estadoAnterior, estadoNuevo);

        verify(mailSender, never()).enviarMail(anyString(), anyString(), anyString(), any());
	}
	
	@Test
    public void testFidelizacionEstadoCanceladoCupon() {
        EstadoDePedido estadoNuevo = mock(EstadoDePedido.class);
        when(estadoNuevo.getTipo()).thenReturn(TipoDeEstado.CANCELADO);
        when(estadoAnterior.getTipo()).thenReturn(TipoDeEstado.CONFIRMADO);

        fidelizacion.actualizar(pedido, estadoAnterior, estadoNuevo);

        verify(mailSender, times(1)).enviarMail(
            eq("test@gmail.com"),
            eq("Termina tu pedido con este cupón"),
            contains("CANCELADO"),
            any(CuponDeDescuento.class));
    }
	
	@Test
    public void testGeneradorEstadoEntregadoFactura() {
        EstadoDePedido estadoNuevo = mock(EstadoDePedido.class);
        when(estadoNuevo.getTipo()).thenReturn(TipoDeEstado.ENTREGADO);

        generador.actualizar(pedido, estadoAnterior, estadoNuevo);

        verify(jose, times(1)).agregarComprobante(any(Factura.class));
    }
	*/
	
	
}


