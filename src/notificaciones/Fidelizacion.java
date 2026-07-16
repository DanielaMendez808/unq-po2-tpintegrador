package notificaciones;

import gestionDePedido.EstadoDePedido;
import gestionDePedido.Pedido;
import pagos.Comprobante;
import pagos.CuponDeDescuento;

public class Fidelizacion implements PedidoObserver {

	public void actualizar(Pedido pedido, EstadoDePedido anterior, EstadoDePedido nuevo) {
		this.enviarCuponDescuento(pedido, anterior, nuevo);
    }
    
    private void enviarCuponDescuento(Pedido pedido, EstadoDePedido anterior, EstadoDePedido nuevo)  {
    	Comprobante cupon = new CuponDeDescuento(pedido.getId(), 5);
		MailSender.enviarMail(pedido.getUsuario().getEmail(),
	              "Termina tu pedido con este cupón", 
	              "Notamos que tu pedido paso de " + anterior.getClass().getSimpleName() +
	              " a " + nuevo.getClass().getSimpleName() + ". Por eso te entregamos este cupón. ¡Disfrútalo!",
	              cupon);
	}

}
