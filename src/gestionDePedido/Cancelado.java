package gestionDePedido;

import notificaciones.Interes;
import notificaciones.PedidoObserver;

public class Cancelado extends EstadoDePedido {
	public Cancelado(Pedido pedido) {
		super(pedido);
	}
	public Interes getInteresAsociado() {
		return Interes.CANCELACION;
	}
	@Override
	public String getNombre() {
		return "Cancelado";
	}

}
