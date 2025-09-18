package modelo;

import java.util.Objects;

public class Mesa {
    //atributos
	private int idMesa;
	private int NumeroMesa;
	private int capacidad;
	
	//constructor 
	public Mesa(int idMesa, int numeroMesa, int capacidad) {
		super();
		this.idMesa = idMesa;
		this.NumeroMesa = numeroMesa;
		this.capacidad = capacidad;
	}
//getters y setters
	public int getIdMesa() {
		return idMesa;
	}

	public void setIdMesa(int idMesa) {
		this.idMesa = idMesa;
	}

	public int getNumeroMesa() {
		return NumeroMesa;
	}

	public void setNumeroMesa(int numeroMesa) {
		NumeroMesa = numeroMesa;
	}

	public int getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(int capacidad) {
		this.capacidad = capacidad;
	}
	@Override
	public int hashCode() {
		return Objects.hash(NumeroMesa, capacidad, idMesa);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Mesa other = (Mesa) obj;
		return NumeroMesa == other.NumeroMesa && capacidad == other.capacidad && idMesa == other.idMesa;
	}
	@Override
	public String toString() {
		return "\nMesa id: "+ idMesa+" ,[Mesa nro: "+NumeroMesa+"]"+", [capacidad:" + capacidad+" personas]" ;
	}
	
	
	
}
