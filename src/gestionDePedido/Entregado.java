package gestionDePedido;

import notificaciones.Interes;

public class Entregado extends EstadoDePedido{
	public Entregado(Pedido pedido) {
		super(pedido);
	}
	public Interes getInteresAsociado() {
		return Interes.ENTREGA;
	}
	@Override
	public String getNombre() {
		return "Entregado";
	}
}
