package examenHerencia;

import java.io.Serializable;

public class Cliente implements Serializable{

	private String nombre;
	private String dni;
	private float gastos = 0;
	public Cliente(String nombre, String dni) {
		super();
		this.nombre = nombre;
		this.dni = dni;
		this.gastos = gastos;
	}
	public float realizarCompra(float compra) {
		gastos += compra;
		return gastos;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDni() {
		return dni;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
	public float getGastos() {
		return gastos;
	}
	public void setGastos(float gastos) {
		this.gastos = gastos;
	}
	@Override
	public String toString() {
		return "Cliente [nombre=" + nombre + ", dni=" + dni + ", gastos=" + gastos + "]";
	}
	
	
	
}
