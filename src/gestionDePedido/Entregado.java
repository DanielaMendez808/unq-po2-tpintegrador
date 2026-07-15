package gestionDePedido;

import notificaciones.PedidoObserver;

public class Entregado extends EstadoDePedido{
	public Entregado(Pedido pedido) {
		super(pedido);
	}
}
