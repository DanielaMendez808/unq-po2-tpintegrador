
package notificaciones;

import gestionDePedido.EstadoDePedido;
import gestionDePedido.Pedido;

public class NotificadorDeEmail implements PedidoObserver {
		private MailSender mailSender;

		public void actualizar(Pedido pedido, EstadoDePedido anterior, EstadoDePedido nuevo) {
			this.enviarCorreo(pedido, anterior, nuevo);
		}
		
		public void enviarCorreo(Pedido pedido, EstadoDePedido anterior, EstadoDePedido nuevo) {
			mailSender.enviarMail(pedido.getUsuario().getEmail(),
		              "Su pedido " + pedido.getId() + " se encuentra " + nuevo.getNombre(), 
		              "El estado de su pedido paso de: " + anterior.getNombre() +
		              " a " + nuevo.getNombre(),
		              null);
		}

		public NotificadorDeEmail(MailSender mailSender) {
			super();
			this.mailSender = mailSender;
		}

	
}
