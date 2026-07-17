package gestionDePedido;

import java.time.LocalDate;

import notificaciones.Interes;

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
	public Interes getInteresAsociado() {
		return Interes.ENVIO;
	}
	@Override
	public String getNombre() {
		return "Enviado";
	}
	
}
