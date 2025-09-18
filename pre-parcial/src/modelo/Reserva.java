package modelo;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class Reserva {

	private int idReserva;
	private Cliente cliente;
	private LocalDate fecha;
	private Mesa mesa;
	private int cantComensales;
	
	public Reserva(int idReserva, Cliente cliente, LocalDate fecha, Mesa mesa, int cantComensales
			) throws Exception {
		super();
		this.idReserva = idReserva;
		this.cliente = cliente;
		this.fecha = fecha;
		this.mesa = mesa;
		setCantComensales( cantComensales);
	
	}

	public int getIdReserva() {
		return idReserva;
	}

	public void setIdReserva(int idReserva) {
		this.idReserva = idReserva;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public Mesa getMesa() {
		return mesa;
	}

	public void setMesa(Mesa mesa) {
		this.mesa = mesa;
	}

	public int getCantComensales() {
		return cantComensales;
	}
// validamos dentro de set
	public void setCantComensales(int cantComensales) throws Exception {
		if(this.mesa.getCapacidad()<cantComensales) {
			throw new Exception ();

		}
	}

	@Override
	public int hashCode() {
		return Objects.hash(cantComensales, cliente, fecha, idReserva, mesa);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Reserva other = (Reserva) obj;
		return cantComensales == other.cantComensales && Objects.equals(cliente, other.cliente)
				&& Objects.equals(fecha, other.fecha) && idReserva == other.idReserva
				&& Objects.equals(mesa, other.mesa);
	}

	@Override
	public String toString() {
		return "Reserva id:" + idReserva + "" + cliente + ", fecha:" + fecha + "" + mesa
				+ ", cantComensales:" + cantComensales ;
	}
	
	//5-validarComensales(cantComensales):bool
	boolean validarComensales(int cantComensales)throws Exception{
		boolean aux=false;
		if (cantComensales>mesa.getCapacidad()) {
			throw new Exception ("se paso de la capacidad de comensales");
		}
		else {
			setCantComensales(cantComensales);
			aux=true;
		}
		return aux;
	}

	
	
}
