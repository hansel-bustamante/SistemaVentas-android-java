package com.example.sistemaventas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

	public static HashMap<String, Producto> productosMap = new HashMap<String, Producto>();
	public static List<PedidoItem> pedidos = new ArrayList<PedidoItem>();
	public static double totalGeneral = 0.0;

	TextView tvTotal;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);

		tvTotal = (TextView) findViewById(R.id.tvTotal);
		Button btnPedido = (Button) findViewById(R.id.btnPedido);
		Button btnDetalle = (Button) findViewById(R.id.btnDetalle);
		Button btnLimpiar = (Button) findViewById(R.id.btnLimpiar);
		Button btnFinalizar = (Button) findViewById(R.id.btnFinalizar);

		cargarProductosDesdeCSV();
		cargarPreciosDesdeCSV();

		btnPedido.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				Intent intent = new Intent(MainActivity.this,
						PedidoActivity.class);
				startActivity(intent);
			}
		});

		btnDetalle.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				Intent intent = new Intent(MainActivity.this,
						DetalleActivity.class);
				startActivity(intent);
			}
		});

		btnLimpiar.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				MainActivity.pedidos.clear();
				MainActivity.totalGeneral = 0.0;
				actualizarTotal();
				Toast.makeText(MainActivity.this, "Pedido limpiado",
						Toast.LENGTH_SHORT).show();
			}
		});

		btnFinalizar.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				Toast.makeText(
						MainActivity.this,
						"Pedido finalizado. Total: "
								+ MainActivity.totalGeneral, Toast.LENGTH_LONG)
						.show();
			}
		});

	}

	private void actualizarTotal() {
		tvTotal.setText("TOTAL A PAGAR: " + String.format("%.2f", totalGeneral));
	}

	private void cargarProductosDesdeCSV() {
		try {
			InputStream is = getAssets().open("productos.csv");
			BufferedReader reader = new BufferedReader(
					new InputStreamReader(is));
			String line;
			reader.readLine(); // Saltar encabezado
			while ((line = reader.readLine()) != null) {
				String[] tokens = line.split(";");
				if (tokens.length >= 6) {
					String codigo = tokens[0];
					String descripcion = tokens[1];
					String unidad = tokens[2];
					int undxenv = Integer.parseInt(tokens[3]);
					String linea = tokens[4];
					int existencia = Integer.parseInt(tokens[5]);

					// Crear el producto con todos los parámetros
					productosMap.put(codigo, new Producto(codigo, descripcion,
							unidad, undxenv, linea, existencia));
				}
			}
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private void cargarPreciosDesdeCSV() {
		try {
			InputStream is = getAssets().open("precios.csv");
			BufferedReader reader = new BufferedReader(
					new InputStreamReader(is));
			String line;
			reader.readLine(); // Saltar encabezado
			while ((line = reader.readLine()) != null) {
				String[] tokens = line.split(";");
				if (tokens.length >= 4) {
					String codigo = tokens[0];
					double precio = Double.parseDouble(tokens[3]);

					// Aquí, tomamos el último precio para el mismo código
					Producto prod = productosMap.get(codigo);
					if (prod != null) {
						prod.precio = precio; // Sobrescribir el precio
					}
				}
			}
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	protected void onResume() {
		super.onResume();
		actualizarTotal();
	}
}
