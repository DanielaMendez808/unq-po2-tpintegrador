package gestionDePedido;

import notificaciones.PedidoObserver;

public class Cancelado extends EstadoDePedido {
	public Cancelado(Pedido pedido) {
		super(pedido);
		setTipo(TipoDeEstado.CANCELADO);
	}
	@Override
	public void actualizar(PedidoObserver suscriptor, Pedido pedido) {
		suscriptor.hagoAlgoCuandoElPedidoSeCancela(pedido);
		
	}

}
