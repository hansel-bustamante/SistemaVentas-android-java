package com.example.sistemaventas;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class DetalleActivity extends Activity {

	TextView tvDetalle;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_detalle);

		tvDetalle = (TextView) findViewById(R.id.tvDetalle);
		Button btnRetornar = (Button) findViewById(R.id.btnRetornar);

		StringBuilder detalle = new StringBuilder();

		// Construir el detalle de todos los productos pedidos
		for (PedidoItem item : MainActivity.pedidos) {
			detalle.append("Código: ").append(item.codigo).append("\n")
					.append("Producto: ").append(item.nombre)
					.append("\n")
					// Cambié "descripcion" por "nombre"
					.append("Cantidad: ").append(item.cantidad).append("\n")
					.append("Total: ")
					.append(String.format("%.2f", item.total)).append("\n\n");
		}

		// Añadir el total general
		detalle.append("TOTAL GENERAL: ").append(
				String.format("%.2f", MainActivity.totalGeneral));

		// Mostrar el detalle en el TextView
		tvDetalle.setText(detalle.toString());

		// Configurar el botón para retornar
		btnRetornar.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				finish(); // Finaliza la actividad y vuelve a la actividad
							// anterior (MainActivity)
			}
		});
	}
}
