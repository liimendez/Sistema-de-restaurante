package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SistemaRestaurante {

	List <Mesa> ListMesas;
	List<Cliente> ListClientes;
	List<Reserva> ListReservas;
	
	public SistemaRestaurante() {
		super();
		this.ListMesas = new ArrayList<>();
		this.ListClientes = new ArrayList<>();
		this.ListReservas = new ArrayList<>();
	}

	public List<Mesa> getListMesas() {
		return ListMesas;
	}

	public void setListMesas(List<Mesa> listMesas) {
		ListMesas = listMesas;
	}

	public List<Cliente> getListClientes() {
		return ListClientes;
	}

	public void setListClientes(List<Cliente> listClientes) {
		ListClientes = listClientes;
	}

	public List<Reserva> getListReservas() {
		return ListReservas;
	}

	public void setListReservas(List<Reserva> listReservas) {
		ListReservas = listReservas;
	}

	@Override
	public int hashCode() {
		return Objects.hash(ListClientes, ListMesas, ListReservas);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SistemaRestaurante other = (SistemaRestaurante) obj;
		return Objects.equals(ListClientes, other.ListClientes) && Objects.equals(ListMesas, other.ListMesas)
				&& Objects.equals(ListReservas, other.ListReservas);
	}

	@Override
	public String toString() {
		return "SistemaRestaurante \n[ListMesas=" + ListMesas + ", ListClientes=" + ListClientes + ", ListReservas="
				+ ListReservas + "]";
	}
	
    // 1. Traer cliente por dni
	
	public Cliente traerCliente(long dni) {
		
        Cliente aux=null;	
        int i=0;
        while(i<ListClientes.size() && aux==null ) {
        	if(ListClientes.get(i).getDni()==dni) {
        		aux= ListClientes.get(i);
        	}  
        	i++;
        }
 	
      return aux;		
	}

    // si el cliente tiene el mismo dni se hace una excep
    public boolean agregarCliente(String nombre, String apellido, long dni, String telefono) throws Exception {
        // Verifica si el cliente ya existe
        if (traerCliente(dni) != null) {
            throw new Exception("Cliente con el mismo DNI ya existe.");
        }
        //si no existe crea un numero id
        int nuevoId = ListClientes.size() + 1;
     
        // Si no existe, crea un nuevo cliente
        Cliente nuevoCliente = new Cliente(nuevoId, nombre, apellido, dni, telefono);
        ListClientes.add(nuevoCliente);
        return true;
    }

	//********************************************************************
	//3_MESAS 
	public Mesa traerMesa(int nroMesa) {
		Mesa aux=null;
		int i=0;
		while(i<ListMesas.size() && aux==null) {
			if(ListMesas.get(i).getNumeroMesa()==nroMesa) {
				aux=ListMesas.get(i);
			}
			i++;
		}
		return aux;
			
	}

	//********************************************************************
	//4 _ excepcion mismo numero
	public boolean agregarMesa(int nroMesa,int capacidad)throws Exception {
		boolean aux=false;
		
		if(traerMesa(nroMesa)!=null) {
		throw new Exception("Error mesa con mismo numero");
		}else {
			int id=1;
			if(ListMesas.size()>1) {
				id=ListMesas.get(ListMesas.size()-1).getIdMesa()+1;
			}
			ListMesas.add(new Mesa( id, nroMesa, capacidad));
			aux=true;
		}
		return aux;
	}
	
	//6_ + traerReserva(int numMes,LocalDate fechaReserva):Reserva

	
	public Reserva traerReserva(int numMesa, LocalDate fechaReserva) {
	    int i = 0;
	    Reserva reservaEncontrada = null;

	    // Iterar sobre la lista de reservas usando un while
	    while (i < ListReservas.size() && reservaEncontrada == null) {
	        Reserva reserva = ListReservas.get(i);

	        // Verifica si la reserva coincide con el número de mesa y la fecha
	        if (reserva.getMesa().getNumeroMesa() == numMesa && reserva.getFecha().equals(fechaReserva)) {
	            reservaEncontrada = reserva;
	        }
	        i++;
	    }

	    return reservaEncontrada; // Devuelve la reserva encontrada o null si no se encontró
	}

	
	//7agregarReserva(cliente,fechaReserva,mesa,cantaComensales):bool
	public boolean agregarReserva(Cliente cliente, LocalDate fechaReserva, Mesa mesa, int cantComensales) throws Exception {
	    // Verifica si ya existe una reserva para esa mesa en esa fecha
	    if (traerReserva(mesa.getNumeroMesa(), fechaReserva) != null) {
	        throw new Exception("La mesa ya está reservada en esa fecha.");
	    }

	    // Verifica que la mesa tenga suficiente capacidad para los comensales
	    if (mesa.getCapacidad() < cantComensales) {
	        throw new Exception("La mesa no tiene capacidad suficiente para la cantidad de comensales.");
	    }

	    // Generar un nuevo ID para la reserva
	    int nuevoIdReserva = ListReservas.size() + 1;

	    // Crea una nueva instancia de Reserva con el nuevo ID
	    Reserva nuevaReserva = new Reserva(nuevoIdReserva, cliente, fechaReserva, mesa, cantComensales);

	    // Valida la cantidad de comensales a través del método en la clase Reserva
	    nuevaReserva.validarComensales(cantComensales);

	    // Agrega la reserva a la lista de reservas
	    ListReservas.add(nuevaReserva);
	    return true;
	}





	   // 8. Traer reservas entre fechas
	public List<Reserva> traerReservasPorFecha(LocalDate desde, LocalDate hasta) {
	    List<Reserva> reservasEnRango = new ArrayList<>();
	    int i = 0;

	    // Iteramos sobre la lista de reservas utilizando un índice
	    while (i < ListReservas.size()) {
	        Reserva reserva = ListReservas.get(i);
	        // Verificamos si la fecha de la reserva está dentro del rango, incluyendo los extremos
	        if (!reserva.getFecha().isBefore(desde) && !reserva.getFecha().isAfter(hasta)) {
	            reservasEnRango.add(reserva);
	        }
	        i++; // Incrementamos el índice
	    }

	    return reservasEnRango;
	}


	
	    // 9. Traer mesas libres por fecha
	public List<Mesa> traerMesasLibresPorFecha(LocalDate fecha) {
	    List<Mesa> mesasLibres = new ArrayList<>();

	    // Recorremos todas las mesas disponibles en el restaurante
	    for (Mesa mesa : ListMesas) {
	        // Verificamos si la mesa tiene alguna reserva en la fecha indicada
	        boolean estaReservada = false;
	        
	        for (Reserva reserva : ListReservas) {
	            if (reserva.getMesa().getNumeroMesa() == mesa.getNumeroMesa() &&
	                reserva.getFecha().equals(fecha)) {
	                estaReservada = true;
	                break;
	            }
	        }

	        // Si no está reservada, la añadimos a la lista de mesas libres
	        if (!estaReservada) {
	            mesasLibres.add(mesa);
	        }
	    }

	    return mesasLibres;  // Retorna la lista de mesas que están libres en la fecha dada
	}

	    
	
}
