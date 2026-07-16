package notificaciones;

import gestionDePedido.EstadoDePedido;
import gestionDePedido.Pedido;

public class NotificadorDeEmail implements PedidoObserver {

	public void actualizar(Pedido pedido, EstadoDePedido anterior, EstadoDePedido nuevo) {
		this.enviarCorreo(pedido, anterior, nuevo);
	}
	
	public void enviarCorreo(Pedido pedido, EstadoDePedido anterior, EstadoDePedido nuevo) {
		MailSender.enviarMail(pedido.getUsuario().getEmail(),
	              "Su pedido " + pedido.getId() + " se encuentra " + nuevo.getClass().getSimpleName(), 
	              "El estado de su pedido paso de: " + anterior.getClass().getSimpleName() +
	              " a " + nuevo.getClass().getSimpleName(),
	              null);
	}

}
