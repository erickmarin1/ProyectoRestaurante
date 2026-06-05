package Main;

import java.time.LocalDate;
import java.util.Scanner;

import Dominio.Platillos;
import Implementacion.LogicaMetodos;

public class Principal {

	@SuppressWarnings("resource")
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner lectura = null;

		String nombre;
		float precio;
		LocalDate fechaRegistro;
		boolean disponible;
		int menPrin;

		Platillos platillo;

		LogicaMetodos imp = new LogicaMetodos();

		do {
			System.out.println("MENU PRINCIPAL");
			System.out.println("1.- ALTA");
			System.out.println("2.- MOSTRAR");
			System.out.println("3.- BUSCAR");
			System.out.println("4.- EDITAR LA DISPONIBILIDAD");
			System.out.println("5.- ELIMINAR");
			System.out.println("6.- SALIR");

			lectura = new Scanner(System.in);
			menPrin = lectura.nextInt();

			switch (menPrin) {
			case 1:
				try {
					System.out.println("Ingrese el Nombre");
					lectura = new Scanner(System.in);
					nombre = lectura.nextLine();

					System.out.println("Ingrese el Precio");
					lectura = new Scanner(System.in);
					precio = lectura.nextFloat();

					System.out.println("Ingrese la Fecha de Registro: (aaaa-mm-dd)");
					lectura = new Scanner(System.in);
					String fecha = lectura.nextLine();

					// polimorfirmo puro -- Casteo
					fechaRegistro = LocalDate.parse(fecha);

					disponible = true;

					// Crear el objeto
					platillo = new Platillos(nombre, precio, fechaRegistro, disponible);

					// Agregar al HasMap
					imp.guardar(platillo);
					System.out.println("Se Guardo");

				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("Erros al Guardar");
				}

				break;

			case 2:
				if (imp.contarReg() > 0)
					imp.mostrar();
				else
					System.out.println("No hay registros");
				break;
			case 3:
				System.out.println("Ingrese el Nombre del Platillo a Buscar");
				lectura = new Scanner(System.in);
				nombre = lectura.nextLine();

				platillo = imp.buscar(nombre);

				if (nombre != null)
					System.out.println(platillo);
				else
					System.out.println("No existe ese Registro");

				break;
			case 4:
				System.out.println("Ingrese el Nombre del Platillo a Editar");
				lectura = new Scanner(System.in);
				nombre = lectura.nextLine();

				platillo = imp.buscar(nombre);

				if (nombre != null) {
					System.out.println("Se Encontro: " + platillo.getNombre() + " " + platillo.isDisponible());

					System.out.println("Ingrese la disponibilidad");
					lectura = new Scanner(System.in);
					disponible = lectura.nextBoolean();

					// actualizar objeto
					platillo.setDisponible(disponible);

					// actualizar en el hasmap
					imp.editar(platillo);
					System.out.println("Se actualizo");
				} else
					System.out.println("No existe ese Registro");

				break;
			case 5:
				if (imp.contarReg() > 0) {
					System.out.println("Ingrese el Nombre del Paltillo a Eliminar");
					lectura = new Scanner(System.in);
					nombre = lectura.nextLine();

					// eliminar
					imp.eliminar(nombre);
					System.out.println("Se Elimino");
				} else
					System.out.println("No hay Registro");
				break;
			case 6:

				break;
			}

		} while (menPrin < 6);

	}

}
