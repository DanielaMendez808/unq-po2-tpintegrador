package gestionDePedido;


import notificaciones.Interes;
import notificaciones.PedidoObserver;

public class Confirmado extends EstadoDePedido{
	public Confirmado(Pedido pedido) {
		super(pedido);
	}
	public void preparar() {
		pedido.setEstadoDePedido(new EnPreparacion(pedido));
	}
	public void cancelar() {
		pedido.reponerStock();
		pedido.setEstadoDePedido(new Cancelado(pedido));
		
	}
	@Override
	public Interes getInteresAsociado() {
		return Interes.CONFIRMACION;
	}
	@Override
	public String getNombre() {
		return "Confirmado";
	}
}
