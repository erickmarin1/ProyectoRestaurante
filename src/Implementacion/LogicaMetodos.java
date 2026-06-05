package Implementacion;

import java.util.HashMap;

import Dominio.Platillos;
import Interface.Metodos;

public class LogicaMetodos implements Metodos{
	
	//Para el tipo de dato de nuestra llave debe ser no primitivo
	private HashMap<String, Platillos> registrosHas = new HashMap<String, Platillos>();

	@Override
	public void guardar(Platillos platillo) {
		// TODO Auto-generated method stub
		registrosHas.put(platillo.getNombre(), platillo);		
	}

	@Override
	public void mostrar() {
		// TODO Auto-generated method stub
		System.out.println(registrosHas);
		
	}

	@Override
	public Platillos buscar(String nombre) {
		// TODO Auto-generated method stub
		return registrosHas.get(nombre);
	}

	@Override
	public void editar(Platillos platillo) {
		// TODO Auto-generated method stub
		registrosHas.put(platillo.getNombre(), platillo);
		
	}

	@Override
	public void eliminar(String nombre) {
		// TODO Auto-generated method stub
		registrosHas.remove(nombre);	
		
	}
	
	public int contarReg() {
		return registrosHas.size();
	}

}
