package gestionDePedido;

import notificaciones.PedidoObserver;

public class Entregado extends EstadoDePedido{
	public Entregado(Pedido pedido) {
		super(pedido);
	}
	@Override
	public void actualizar(PedidoObserver suscriptor, Pedido pedido, EstadoDePedido nuevo, EstadoDePedido anterior) {
		suscriptor.hagoAlgoCuandoElPedidoSeEntrega(pedido, nuevo, anterior);
		
	}
	@Override
	public String getNombre() {
		return "Entregado";
	}
}
