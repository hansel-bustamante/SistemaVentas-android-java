package com.example.sistemaventas;

//Clase PedidoItem
public class PedidoItem {
	public String codigo;
	public String nombre;
	public int cantidad;
	public double total;

	public PedidoItem(String codigo, String nombre, int cantidad, double total) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.cantidad = cantidad;
		this.total = total;
	}
}
