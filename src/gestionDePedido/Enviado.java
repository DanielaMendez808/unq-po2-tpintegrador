package gestionDePedido;

import java.time.LocalDate;

import notificaciones.PedidoObserver;

public class Enviado extends EstadoDePedido {
	public Enviado(Pedido pedido) {
		super(pedido);
	}
	public void entregar() {
		pedido.setEstadoDePedido(new Entregado(pedido));
		pedido.setFecha(LocalDate.now());
		pedido.getGestor().notificarQueElPedidoSeEntrego(pedido);
	}
	public void cancelar() {
		pedido.reembolsarCostoDeProductos();
		pedido.setEstadoDePedido(new Cancelado(pedido));
		pedido.getGestor().notificarQueElPedidoSeCancelo(pedido);
	}
	
}
