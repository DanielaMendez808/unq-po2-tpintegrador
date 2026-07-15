package gestionDePedido;

public class EnPreparacion extends EstadoDePedido {
	public EnPreparacion(Pedido pedido) {
		super(pedido);
	}
	public void enviar() {
		pedido.setEstadoDePedido(new Enviado(pedido));
		pedido.getGestor().notificarQueElPedidoSeEnvio(pedido);
	}
	public void cancelar() {
		pedido.reembolsarCostoDeEnvio();
		pedido.reembolsarCostoDeProductos(); //primero reembolsar porque sino pierdo la variable de costoTotal
		pedido.reponerStock(); 
		pedido.setEstadoDePedido(new Cancelado(pedido));
		pedido.getGestor().notificarQueElPedidoSeCancelo(pedido);
	}
}
