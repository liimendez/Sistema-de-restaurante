package test;

import java.time.LocalDate;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import modelo.Cliente;

import modelo.Mesa;
import modelo.Reserva;
import modelo.SistemaRestaurante;
import modelo.Tiempo;

public class TestCu {

	public static void main(String[] args) {
		
	SistemaRestaurante restaurante = new SistemaRestaurante();	
//agregamos clientes		    
      try {
		restaurante.agregarCliente("Rodrigo","sanchez",32694053,"+541179456274");
		   restaurante.agregarCliente("Adriana","diaz",31953256,"+541179456300");
		      restaurante.agregarCliente("marcos","garcia",34096528,"+541179688271");
		    
	} catch (Exception e) {
		// TODO Bloque catch generado automáticamente
		e.printStackTrace();
		
	}
// agregamos mesas 
      try {
		restaurante.agregarMesa(1, 2);
	      restaurante.agregarMesa(2, 2);
	      restaurante.agregarMesa(3, 4);
	      restaurante.agregarMesa(4, 6);
	      restaurante.agregarMesa(5, 4);
	      restaurante.agregarMesa(6, 2);
	} catch (Exception e) {
		// TODO Bloque catch generado automáticamente
		e.printStackTrace();
	}
    
//-3-----------------------agregamos reservas-----------------------------

	try {
		restaurante.agregarReserva(restaurante.traerCliente(32694053),LocalDate.of(2023, 8, 15),restaurante.traerMesa(1),2);
		restaurante.agregarReserva(restaurante.traerCliente(31953256),LocalDate.of(2023, 8, 15),restaurante.traerMesa(4),4);
		restaurante.agregarReserva(restaurante.traerCliente(34096528),LocalDate.of(2023, 8, 25),restaurante.traerMesa(5),4);
	} catch (Exception e) {
		// TODO Bloque catch generado automáticamente
		e.printStackTrace();
	}
	
		 // Agregar prueba para traer reservas entre fechas-----------------------------------------
		 System.out.println("\n-------- CU ---1 ---traer e imprimir------");
        System.out.println(" Reservas entre 2023-8-15 y 2023-8-20:");
        System.out.println("------------------------------------------");

       List<Reserva> reservasEnRango = restaurante.traerReservasPorFecha(LocalDate.of(2023, 8, 15), LocalDate.of(2023, 8, 20));
        for (Reserva reserva : reservasEnRango) {
            System.out.println(reserva);
        }

		 // traer mesas libres en la fecha----------------------------------------- 
        System.out.println("\n-------- CU --- 2 ---traer e imprimir------");
        System.out.println("mesas libres en la fecha: 2023-8-15");
        System.out.println("------------------------------------------");
        
        
        List<Mesa> libreEnRango = restaurante.traerMesasLibresPorFecha(LocalDate.of(2023, 8, 15));
        
        for (Mesa mesa : libreEnRango) {
            System.out.println(mesa);
        }
        
        System.out.println("\n--- CU --- 3 ---intentar agregar nuevamente------");
        System.out.println("---------------------------------------------------");
        
        try {
			restaurante.agregarCliente("Adriana","diaz",31953256,"+541179456300");
		} catch (Exception e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		}
        
        System.out.println("---------------------------------------------------");
        System.out.println("\n--- CU --- 4 ---intentar agregar nuevamente------");
        try {
			restaurante.agregarMesa(3, 4);
		} catch (Exception e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		}
        System.out.println("---------------------------------------------------");
        System.out.println("\n--- CU --- 5 ---agregar siguiente reserva-----"); 
        try {
			restaurante.agregarReserva(restaurante.traerCliente(32694053),LocalDate.of(2023, 8, 25),restaurante.traerMesa(5),4);
		} catch (Exception e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		}
        System.out.println("---------------------------------------------------");
        System.out.println("\n--- CU --- 6 ---agregar siguiente reserva-----"); 
        
        try {
			restaurante.agregarReserva(restaurante.traerCliente(31953256),LocalDate.of(2023, 8, 17),restaurante.traerMesa(6),4);
		} catch (Exception e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		}
        
        
        
        
        
	}

}
