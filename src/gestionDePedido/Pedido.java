package gestionDePedido;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import Exceptions.ErrorAlCambiarEstadoDePedido;
import catalogoEItems.AppEcommerce;
import catalogoEItems.Item;
import notificaciones.PedidoObserver;
import pagos.NotaDeCredito;

public class Pedido {
	private Usuario usuario;
	private MetodoDeEnvio metodoDeEnvio;
	private EstadoDePedido estadoActual;
	private List <Item> carrito;
	private Direccion direccionDeEntrega;
	private Sucursal sucursalElegida;
	private String idPago;
	private LocalDate fecha;
	private Map<EstadoDePedido, Set<PedidoObserver>> suscriptores = new HashMap <>();
	private EstadoDePedido confirmado;
	private EstadoDePedido enviado;
	private EstadoDePedido entregado;
	private EstadoDePedido cancelado;
	private EstadoDePedido enPreparacion;
	private EstadoDePedido borrador;
	
	public double precioAPagar() {
		return carrito.stream().mapToDouble(item->item.precioBaseCalculado()).sum();
		
	}
	
	public Pedido(Usuario usuario, LocalDate fecha) {
		this.usuario = usuario;
		this.borrador = new Borrador(this);
		this.estadoActual = borrador;
		this.carrito = new ArrayList <>(); //admite items repetidos;
		this.fecha = fecha;
		this.confirmado = new Confirmado(this);
		this.enviado = new Enviado(this);
		this.entregado = new Entregado(this);
		this.cancelado = new Cancelado(this);
		this.enPreparacion = new EnPreparacion(this);
		AppEcommerce.getInstancia().agregarPedidoAHistorial(this);
		AppEcommerce.getInstancia().setearSubscribers(this);
	}

	/////////////////////ESTADO DE PEDIDO/////////////////////////////////////
	public void setEstadoDePedido(EstadoDePedido nuevoEstado) {
		EstadoDePedido anterior = this.estadoActual;
		this.estadoActual= nuevoEstado;
		this.notificar(anterior, nuevoEstado);
	}
	
	public void reponerStock() {
		carrito.stream().forEach(item->item.incrementarStock());
		carrito.clear();
	}
	
	public void decrementarStock() {
		carrito.stream().forEach(item->item.decrementarStock());
		
	}
	
	public void incrementarStock() {
		carrito.stream().forEach(item->item.incrementarStock());
	}
	
	public void reembolsarCostoDeProductos(){
		usuario.agregarComprobante(new NotaDeCredito(getId(), precioAPagar()));
		
	}
	public void reembolsarCostoDeEnvio() {
		usuario.agregarComprobante(new NotaDeCredito(getId(), this.costoEnvio()));
	}
	public void validarQueElItemEstaEnElCarrito(Item item) {
		if(!this.getCarrito().contains(item)) {
			throw new ErrorAlCambiarEstadoDePedido("No hay"+item.getNombre()+ "en el carrito");
		}
	}
	
/////////////////////////////////////////////////////////////////////////////
	public float costoEnvio() {
        return metodoDeEnvio.calcularCosto(this);
    }
	
	public int diasEstimados() {
        return metodoDeEnvio.diasEstimados(this);
    }
	
	public MetodoDeEnvio getMetodoDeEnvio() {
		return metodoDeEnvio;
	}
	public void setMetodoDeEnvio(MetodoDeEnvio metodo, Sucursal sucursal) {
		this.metodoDeEnvio = metodo;
		this.sucursalElegida = sucursal;
    } 
	
	public double getPesoTotal() {
		return  carrito.stream().mapToDouble(item->item.getPeso()).sum();
	}
	
	public Direccion getDireccionDeEntrega() {
		return direccionDeEntrega;
	}
	
	public List<Item> getCarrito() {
		return carrito;
	}
	
	public Sucursal getSucursal() {
		return sucursalElegida;
	}
	
	public Usuario getUsuario() {
		return usuario;
	}
	public String getId() {
		return idPago;
	}
	
	public void setId(String id) {
		this.idPago = id;
	}
	
	public LocalDate getFecha() {
		return fecha;
	}
	
	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
	
	public Set<PedidoObserver> getSuscriptores() {
		Set<PedidoObserver> subs = new HashSet<>();
	    for (Set<PedidoObserver> lista : suscriptores.values()) {
	    	subs.addAll(lista);
	    }
	    return subs;
	}
	
	public void agregarSuscriptor(EstadoDePedido estado, PedidoObserver suscriptor) {
	    Set<PedidoObserver> setDeEstado = suscriptores.get(estado);
	    if (setDeEstado == null) {
	        setDeEstado = new HashSet<>();
	    }
	    setDeEstado.add(suscriptor);
	    suscriptores.put(estado, setDeEstado);
	}
	
	public void eliminarSuscriptor(EstadoDePedido estado, PedidoObserver suscriptor) {
		Set<PedidoObserver> setDeEstado = suscriptores.get(estado);
		setDeEstado.remove(suscriptor);
	}
	
	//private para que nadie modifique
	private void notificar(EstadoDePedido anterior, EstadoDePedido nuevo) {
		Set<PedidoObserver> subsANotificar = suscriptores.getOrDefault(nuevo, Collections.emptySet());
		for(PedidoObserver suscriptor : subsANotificar) {
			suscriptor.actualizar(this, anterior, nuevo);
		}
	}
	
	public void setEnvio(Direccion direccion, Sucursal sucursal,  MetodoDeEnvio metodo) {
		this.setMetodoDeEnvio(metodo, sucursal);
		this.setDireccionDeEntrega(direccion);
	}

	public void setDireccionDeEntrega(Direccion direccionDeEntrega) {
		this.direccionDeEntrega = direccionDeEntrega;
	}

	public EstadoDePedido getEstadoActual() {
		return estadoActual;
	}
	
	public EstadoDePedido getConfirmado() {
        return confirmado;
    }

	public EstadoDePedido getEnviado() {
		return enviado;
	}

	public EstadoDePedido getEntregado() {
		return entregado;
	}

	public EstadoDePedido getCancelado() {
		return cancelado;
	}
	
	public EstadoDePedido getEnPreparacion() {
		return enPreparacion;
	}
	
	public EstadoDePedido getBorrador() {
		return borrador;
	}

}
