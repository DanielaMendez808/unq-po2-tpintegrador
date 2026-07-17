package gestionDePedido;

import Exceptions.ErrorAlCambiarEstadoDePedido;
import catalogoEItems.Item;
import notificaciones.PedidoObserver;
import notificaciones.Interes;

public abstract class EstadoDePedido {
	
	protected Pedido pedido;
	
	protected EstadoDePedido(Pedido pedido) {
		super();
		this.pedido=pedido;
	}
	public abstract Interes getInteresAsociado();
	public abstract String getNombre();
	
	public void actualizar(PedidoObserver suscriptor, Pedido pedido) {}
	
	public void agregarItem(Item item) {
        throw new ErrorAlCambiarEstadoDePedido("No se pueden agregar ítems en el estado actual: " + pedido.getEstadoActual());
    }
	public void quitarItem(Item item) {
		throw new ErrorAlCambiarEstadoDePedido("No se pueden agregar ítems en el estado actual: " + pedido.getEstadoActual());
	}
	public void confirmar() {
		throw new ErrorAlCambiarEstadoDePedido("No se puede confirmar el pedido desde este estado");
	}
	public void cancelar() {
		throw new ErrorAlCambiarEstadoDePedido("No se puede cancelar el pedido desde este estado");
	}
	public void preparar() {
		throw new ErrorAlCambiarEstadoDePedido("No se puede preparar el pedido desde este estado");
	}
	public void enviar() {
		throw new ErrorAlCambiarEstadoDePedido("No se puede enviar  el pedido desde este estado");
	}
	public void entregar() {
		throw new ErrorAlCambiarEstadoDePedido("No se puede entregar  el pedido desde este estado");
	}

}
