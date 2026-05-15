package com.example.sistemaventas;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class PedidoActivity extends Activity {

	EditText etCodigo, etCantidad;
	Button btnPedir;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_pedido);

		etCodigo = (EditText) findViewById(R.id.etCodigo);
		etCantidad = (EditText) findViewById(R.id.etCantidad);
		btnPedir = (Button) findViewById(R.id.btnPedir);

		btnPedir.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				String codigo = etCodigo.getText().toString().trim();
				String cantidadStr = etCantidad.getText().toString().trim();

				// Validar que ambos campos tengan datos
				if (TextUtils.isEmpty(codigo) || TextUtils.isEmpty(cantidadStr)) {
					Toast.makeText(PedidoActivity.this,
							"Ingrese código y cantidad", Toast.LENGTH_SHORT)
							.show();
					return;
				}

				// Validar que la cantidad sea un número válido
				int cantidad = 0;
				try {
					cantidad = Integer.parseInt(cantidadStr);
				} catch (NumberFormatException e) {
					Toast.makeText(PedidoActivity.this, "Cantidad no válida",
							Toast.LENGTH_SHORT).show();
					return;
				}

				// Buscar el producto por código
				Producto prod = MainActivity.productosMap.get(codigo);

				// Verificar que el producto exista y tenga un precio mayor a 0
				if (prod != null && prod.precio > 0) {
					// Calcular el total
					double total = cantidad * prod.precio;

					// Actualizar el total general en MainActivity
					MainActivity.totalGeneral += total;

					// Agregar el pedido a la lista de pedidos
					MainActivity.pedidos.add(new PedidoItem(codigo,
							prod.descripcion, cantidad, total));

					// Mostrar un mensaje de éxito
					Toast.makeText(PedidoActivity.this, "Producto agregado",
							Toast.LENGTH_SHORT).show();

					// Volver a la actividad principal
					finish();
				} else {
					Toast.makeText(PedidoActivity.this,
							"Producto no encontrado o sin precio",
							Toast.LENGTH_SHORT).show();
				}
			}
		});
	}
}
