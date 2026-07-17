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
	}
	public void cancelar() {
		pedido.reembolsarCostoDeProductos();
		pedido.setEstadoDePedido(new Cancelado(pedido));
	}
	@Override
	public void actualizar(PedidoObserver suscriptor, Pedido pedido, EstadoDePedido nuevo, EstadoDePedido anterior) {
		suscriptor.hagoAlgoCuandoElPedidoSeEnvia(pedido, nuevo, anterior);
		
	}
	@Override
	public String getNombre() {
		return "Enviado";
	}
	
}
