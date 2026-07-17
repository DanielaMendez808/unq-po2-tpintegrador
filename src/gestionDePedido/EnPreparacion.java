package gestionDePedido;

import notificaciones.Interes;

public class EnPreparacion extends EstadoDePedido {
	public EnPreparacion(Pedido pedido) {
		super(pedido);
	}
	public void enviar() {
		pedido.setEstadoDePedido(new Enviado(pedido));
	}
	public void cancelar() {
		pedido.reembolsarCostoDeEnvio();
		pedido.reembolsarCostoDeProductos(); //primero reembolsar porque sino pierdo la variable de costoTotal
		pedido.reponerStock(); 
		pedido.setEstadoDePedido(new Cancelado(pedido));
	}
	public Interes getInteresAsociado() {
		return Interes.PREPARACION;
	}
	@Override
	public String getNombre() {
		return "En Preparacion";
	}
}
