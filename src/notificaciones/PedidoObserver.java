package notificaciones;

import gestionDePedido.EstadoDePedido;
import gestionDePedido.Pedido;

public abstract class PedidoObserver {

	
	//void actualizar(Pedido pedido, EstadoDePedido estadoAnterior, EstadoDePedido estadoNuevo);
	public void hagoAlgoCuandoElPedidoSeEntrega(Pedido pedido) {}
	public void hagoAlgoCuandoElPedidoSeCancela(Pedido pedido) {}
	public void hagoAlgoCuandoElPedidoSeConfirma(Pedido pedido) {}
	public void hagoAlgoCuandoElPedidoSeEnvia(Pedido pedido) {}
}
