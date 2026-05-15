package com.example.sistemaventas;

//Clase Producto
public class Producto {
	public String codigo;
	public String descripcion;
	public String unidad;
	public int undxenv;
	public String linea;
	public int existencia;
	public double precio; // Asegúrate de que este campo exista

	public Producto(String codigo, String descripcion, String unidad,
			int undxenv, String linea, int existencia) {
		this.codigo = codigo;
		this.descripcion = descripcion;
		this.unidad = unidad;
		this.undxenv = undxenv;
		this.linea = linea;
		this.existencia = existencia;
		this.precio = 0.0; // Puedes inicializar el precio a 0 si no se tiene en
							// ese momento
	}
}
