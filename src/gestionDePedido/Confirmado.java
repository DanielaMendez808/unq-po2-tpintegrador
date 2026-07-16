package gestionDePedido;

public class Confirmado extends EstadoDePedido{
	public Confirmado(Pedido pedido) {
		super(pedido);
	}
	public void preparar() {
		pedido.setEstadoDePedido(pedido.getEnPreparacion());
	}
	public void cancelar() {
		pedido.reponerStock();
		pedido.setEstadoDePedido(pedido.getCancelado());
	}
	
}
