package gestionDePedido;

import notificaciones.PedidoObserver;

public class Entregado extends EstadoDePedido{
	public Entregado(Pedido pedido) {
		super(pedido);
		setTipo(TipoDeEstado.ENTREGADO);
	}
	@Override
	public void actualizar(PedidoObserver suscriptor, Pedido pedido) {
		suscriptor.hagoAlgoCuandoElPedidoSeEntrega(pedido);
		
	}
}
