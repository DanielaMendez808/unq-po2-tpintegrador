package gestionDePedido;

import notificaciones.PedidoObserver;

public class Cancelado extends EstadoDePedido {
	public Cancelado(Pedido pedido) {
		super(pedido);
	}
	@Override
	public void actualizar(PedidoObserver suscriptor, Pedido pedido,EstadoDePedido nuevo, EstadoDePedido anterior) {
		suscriptor.hagoAlgoCuandoElPedidoSeCancela(pedido, nuevo, anterior);
		
	}
	@Override
	public String getNombre() {
		return "Cancelado";
	}

}
