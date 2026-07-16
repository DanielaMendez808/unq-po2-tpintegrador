package notificaciones;

import gestionDePedido.EstadoDePedido;
import gestionDePedido.Pedido;
import pagos.Comprobante;
import pagos.Factura;

public class GeneradorDeFactura implements PedidoObserver{
	
	public void actualizar(Pedido pedido, EstadoDePedido anterior, EstadoDePedido nuevo) {
            this.crearFactura(pedido);
    }
	
	public void hagoAlgoCuandoElPedidoSeEntrega(Pedido pedido) {
		this.crearFactura(pedido);
	}
	
    private void crearFactura(Pedido pedido) {
    	Comprobante factura = new Factura(pedido.getId(), pedido.precioAPagar());
    	pedido.getUsuario().agregarComprobante(factura);
    }

	public GeneradorDeFactura() {
		super();
	}
    
}
