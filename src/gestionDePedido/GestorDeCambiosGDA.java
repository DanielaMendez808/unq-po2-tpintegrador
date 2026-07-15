package gestionDePedido;

import java.util.List;
import java.util.Map;
import java.util.Set;

import notificaciones.InteresadosEnCancelacion;
import notificaciones.InteresadosEnConfirmacion;
import notificaciones.InteresadosEnEntrega;
import notificaciones.InteresadosEnEnvio;
import notificaciones.PedidoObserver;

public class GestorDeCambiosGDA { //posible patron singleton y cuando lo creo, creo el map con todos los estados de un Pedido?
	private Set<InteresadosEnConfirmacion> suscriptosAConfirmacion;
	private Set<InteresadosEnEnvio> suscriptosAEnvio;
	private Set<InteresadosEnEntrega> suscriptosAEntrega;
	private Set<InteresadosEnCancelacion> suscriptosACancelacion;
	
	public void registrarParaNotificacionDeConfirmacion(Pedido pedido, InteresadosEnConfirmacion observador){
		suscriptosAConfirmacion.add(observador);
	}
	public void notificarQueElPedidoSeConfirmo(Pedido pedido) {
		for(InteresadosEnConfirmacion interesado : suscriptosAConfirmacion) {
			interesado.hagoAlgoCuandoElPedidoSeConfirma(pedido);
		}
	}
	//////////////////////////////////
	public void registrarParaNotificacionDeEnvio(Pedido pedido, InteresadosEnEnvio observador){
		suscriptosAEnvio.add(observador);
	}
	public void notificarQueElPedidoSeEnvio(Pedido pedido) {
		for(InteresadosEnEnvio interesado : suscriptosAEnvio) {
			interesado.hagoAlgoCuandoElPedidoSeEnvia(pedido);
		}
	}
	//////////////////////////
	public void registrarParaNotificacionDeEntrega(Pedido pedido, InteresadosEnEntrega observador){
		suscriptosAEntrega.add(observador);
	}
	public void notificarQueElPedidoSeEntrego(Pedido pedido) {
		for(InteresadosEnEntrega interesado : suscriptosAEntrega) {
			interesado.hagoAlgoCuandoElPedidoSeEntrega(pedido);
		}
	}
	///////////////////////////////
	public void registrarParaNotificacionDeCancelacion(Pedido pedido, InteresadosEnCancelacion observador){
		suscriptosACancelacion.add(observador);
	}
	public void notificarQueElPedidoSeCancelo(Pedido pedido) {
		for(InteresadosEnCancelacion interesado : suscriptosACancelacion) {
			interesado.hagoAlgoCuandoElPedidoSeCancela(pedido);
		}
	}
}
