package gestionDePedido;

public class EnPreparacion extends EstadoDePedido {
	public EnPreparacion(Pedido pedido) {
		super(pedido);
	}
	public void enviar() {
		pedido.setEstadoDePedido(pedido.getEnviado());
	}
	public void cancelar() {
		pedido.reembolsarCostoDeEnvio();
		pedido.reembolsarCostoDeProductos(); //primero reembolsar porque sino pierdo la variable de costoTotal
		pedido.reponerStock(); 
		pedido.setEstadoDePedido(pedido.getCancelado());
	}
}
