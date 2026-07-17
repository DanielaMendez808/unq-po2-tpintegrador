package gestionDePedido;

import catalogoEItems.Item;
import notificaciones.Interes;

public class Borrador extends EstadoDePedido{
	public Borrador(Pedido pedido){
		super(pedido);
	}
	@Override
	public void agregarItem(Item item ) {
		item.validarQueHayStockDelItem();
		pedido.getCarrito().add(item);
		
	}
	@Override
	public void quitarItem(Item item) {
		pedido.validarQueElItemEstaEnElCarrito(item);
		pedido.getCarrito().remove(item);
		
	}
	
	// si el cliente eligio retiro en sucursal, la revision de si hay stock se hace cuando se confirma 
	@Override
	public void confirmar() {
			pedido.setEnvio(pedido.getUsuario().getDirección(), 
					        pedido.getUsuario().getSucursalPreferida(),
			                pedido.getUsuario().getEnvioPreferido());
			pedido.decrementarStock();
			pedido.setEstadoDePedido(new Confirmado(pedido));
	}
	@Override
	public void cancelar() {
		pedido.setEstadoDePedido(new Cancelado(pedido));
	}
	@Override
	public Interes getInteresAsociado() {
		return Interes.BORRADOR;
	}
	@Override
	public String getNombre() {
		return "Borrador";
	}

}
