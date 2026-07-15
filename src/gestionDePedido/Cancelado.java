package gestionDePedido;

import notificaciones.PedidoObserver;

public class Cancelado extends EstadoDePedido {
	public Cancelado(Pedido pedido) {
		super(pedido);
	}

}
