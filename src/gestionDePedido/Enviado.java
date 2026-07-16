package gestionDePedido;

import java.time.LocalDate;

public class Enviado extends EstadoDePedido {
	public Enviado(Pedido pedido) {
		super(pedido);
	}
	public void entregar() {
		pedido.setEstadoDePedido(pedido.getEntregado());
		pedido.setFecha(LocalDate.now());
	}
	public void cancelar() {
		pedido.reembolsarCostoDeProductos();
		pedido.setEstadoDePedido(pedido.getCancelado());
	}
}
