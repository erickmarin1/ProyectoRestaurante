package Interface;

import Dominio.Platillos;

public interface Metodos {
	
	public void guardar(Platillos platillo);
	public void mostrar ();
	public Platillos buscar (String nombre);
	public void editar(Platillos platillo);
	public void eliminar(String nombre);

}
