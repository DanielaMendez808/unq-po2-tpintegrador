package gestionDePedido;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import notificaciones.Fidelizacion;
import notificaciones.GeneradorDeFactura;
import notificaciones.Interes;
import notificaciones.MailSender;
import notificaciones.NotificadorDeEmail;
import notificaciones.PedidoObserver;

public class GestorDeCambiosGDA { //posible patron singleton y cuando lo creo, creo el map con todos los estados de un Pedido?
    private static GestorDeCambiosGDA instanciaUnica;
	private Map<Interes,Set<PedidoObserver>> interesados;
	private MailSender mailSender;
	
	private GestorDeCambiosGDA() {
        this.interesados = new HashMap<>();
        
        for (Interes interes : Interes.values()) {
            this.interesados.put(interes, new HashSet<>());
        }
    }
	
	public static GestorDeCambiosGDA getInstancia() {
        if (instanciaUnica == null) {
            instanciaUnica = new GestorDeCambiosGDA();
        }
        return instanciaUnica;
    }
	
	public void registrarInteres(PedidoObserver observador, Interes interes) {
		Set<PedidoObserver> observadores = interesados.get(interes);
		    observadores.add(observador);
	}
		
	public void notificar(Pedido pedido, EstadoDePedido anterior, EstadoDePedido nuevo, Interes interes) {
		Set<PedidoObserver> observadores = interesados.get(interes);
		for(PedidoObserver observador : observadores) {
		observador.actualizar(pedido,anterior,nuevo);
		}
	}
	public void agregarObservadores(Pedido pedido) {
		registrarInteres(new Fidelizacion (this.mailSender), Interes.CANCELACION);
		registrarInteres(new NotificadorDeEmail(this.mailSender),Interes.CONFIRMACION);
		registrarInteres(new NotificadorDeEmail(this.mailSender),Interes.ENTREGA);
		registrarInteres(new NotificadorDeEmail(this.mailSender),Interes.ENVIO);
		registrarInteres(new GeneradorDeFactura(),Interes.ENTREGA);
	}
	public void setMailSender(MailSender mailSender) {
        this.mailSender = mailSender;
    }
}
