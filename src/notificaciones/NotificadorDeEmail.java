package notificaciones;

import gestionDePedido.EstadoDePedido;
import gestionDePedido.Pedido;


public class NotificadorDeEmail implements InteresadosEnConfirmacion,InteresadosEnEnvio,InteresadosEnEntrega {
	
	private MailSender mailSender;
	
	public NotificadorDeEmail(MailSender mailSender) {
        this.mailSender = mailSender;
    }
	
//	public void actualizar(Pedido pedido, EstadoDePedido anterior, EstadoDePedido nuevo) {
//		if (nuevo.getTipo() == TipoDeEstado.CONFIRMADO ||
//			nuevo.getTipo() == TipoDeEstado.ENVIADO ||
//			nuevo.getTipo() == TipoDeEstado.ENTREGADO) {
//            this.enviarCorreo(pedido, anterior, nuevo);
//        }
		
//	} //agregarEstadoPorCorreo map evento por estado para actualizar estados
	
	public void hagoAlgoCuandoElPedidoSeConfirma(Pedido pedido) {
		this.enviarCorreo(pedido);
	}
	
	public void hagoAlgoCuandoElPedidoSeEnvia(Pedido pedido) {
		this.enviarCorreo(pedido);
	}
	public void hagoAlgoCuandoElPedidoSeEntrega(Pedido pedido) {
		this.enviarCorreo(pedido);
	}
	
	
	//saco lo del estado anterior porque no interesa, y el estado actual lo puedo sacar de informacion del pedido.
	public void enviarCorreo(Pedido pedido) {
		mailSender.enviarMail(pedido.getUsuario().getEmail(),
	              "Su pedido " + pedido.getId() + " se encuentra " + pedido.getEstadoActual(), 
	              "El estado de su pedido paso a: " + pedido.getEstadoActual(),null);
	}

}
