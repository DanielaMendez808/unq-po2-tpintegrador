package notificaciones;

import gestionDePedido.EstadoDePedido;
import gestionDePedido.Pedido;
import pagos.Comprobante;
import pagos.CuponDeDescuento;

public class Fidelizacion  extends PedidoObserver {
	
	private MailSender mailSender;
	
	public Fidelizacion(MailSender mailSender) {
        this.mailSender = mailSender;
    }
	public void hagoAlgoCuandoElPedidoSeCancela(Pedido pedido, EstadoDePedido nuevo, EstadoDePedido anterior) {
		this.enviarCuponDescuento(pedido, nuevo, anterior);
	}
	
	
	
//	public void actualizar(Pedido pedido, EstadoDePedido anterior, EstadoDePedido nuevo) {
 //       if (nuevo.getTipo() == TipoDeEstado.CANCELADO) {
 //           this.enviarCuponDescuento(pedido, anterior, nuevo);
 //       }
 //   }
    
	 private void enviarCuponDescuento(Pedido pedido, EstadoDePedido anterior, EstadoDePedido nuevo)  {
	    	Comprobante cupon = new CuponDeDescuento(pedido.getId(), 5);
			mailSender.enviarMail(pedido.getUsuario().getEmail(),
		              "Termina tu pedido con este cupón", 
		              "Notamos que tu pedido paso de " + anterior.getNombre() +
		              " a " + nuevo.getNombre() + ". Por eso te entregamos este cupón. ¡Disfrútalo!",
		              cupon);
		}


}
