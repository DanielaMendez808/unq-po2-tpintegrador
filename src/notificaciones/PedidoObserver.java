package notificaciones;

import gestionDePedido.EstadoDePedido;
import gestionDePedido.Pedido;

public abstract class PedidoObserver {

	
	//void actualizar(Pedido pedido, EstadoDePedido estadoAnterior, EstadoDePedido estadoNuevo);
	public void hagoAlgoCuandoElPedidoSeEntrega(Pedido pedido, EstadoDePedido nuevo, EstadoDePedido anterior) {}
	public void hagoAlgoCuandoElPedidoSeCancela(Pedido pedido, EstadoDePedido nuevo, EstadoDePedido anterior) {}
	public void hagoAlgoCuandoElPedidoSeConfirma(Pedido pedido, EstadoDePedido nuevo, EstadoDePedido anterior) {}
	public void hagoAlgoCuandoElPedidoSeEnvia(Pedido pedido, EstadoDePedido nuevo, EstadoDePedido anterior) {}
}
