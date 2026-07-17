package notificaciones;

import gestionDePedido.EstadoDePedido;
import gestionDePedido.Pedido;

public class NotificadorDeEmail extends PedidoObserver {
	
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
		
	public void hagoAlgoCuandoElPedidoSeConfirma(Pedido pedido, EstadoDePedido nuevo, EstadoDePedido anterior) {
		this.enviarCorreo(pedido, nuevo, anterior);
	}
	
	public void hagoAlgoCuandoElPedidoSeEnvia(Pedido pedido, EstadoDePedido nuevo, EstadoDePedido anterior) {
		this.enviarCorreo(pedido, nuevo, anterior);
	}
	public void hagoAlgoCuandoElPedidoSeEntrega(Pedido pedido, EstadoDePedido nuevo, EstadoDePedido anterior) {
		this.enviarCorreo(pedido, nuevo, anterior);
	}
	
	
	public void enviarCorreo(Pedido pedido, EstadoDePedido nuevo, EstadoDePedido anterior) {
		mailSender.enviarMail(pedido.getUsuario().getEmail(),
	              "Su pedido " + pedido.getId() + " se encuentra " + nuevo.getNombre(), 
	              "El estado de su pedido paso de: " + anterior.getNombre() +
	              " a " + nuevo.getNombre(),
	              null);
	}
}
