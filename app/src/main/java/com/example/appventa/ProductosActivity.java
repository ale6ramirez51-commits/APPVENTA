package com.example.appventa;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import android.text.Editable;
import android.text.TextWatcher;

public class ProductosActivity extends AppCompatActivity {
    private List<Producto> listaOriginal;
    private List<Producto> listaFiltrada;
    private ProductoAdapter adapter;
    private EditText etBuscar;
    private Button btnVentas;
    private Button btnApi;
    private Button btnCerrarSesion;
    private TextView tvUsuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_productos);

        tvUsuario = findViewById(R.id.tvUsuario);
        etBuscar = findViewById(R.id.etBuscarProducto);
        ListView lvProductos = findViewById(R.id.lvProductos);
        btnVentas = findViewById(R.id.btnVentas);
        btnApi = findViewById(R.id.btnApi);
        btnCerrarSesion = findViewById(R.id.btnCerrarSesion);

        tvUsuario.setText("admin");

        listaOriginal = new ArrayList<>();
        listaOriginal.add(new Producto("Coca Cola", 350, 20, R.drawable.cocacola));
        listaOriginal.add(new Producto("Oreo", 450, 10, R.drawable.oreo));
        listaOriginal.add(new Producto("Sabritas", 560, 23, R.drawable.sabritas));
        listaOriginal.add(new Producto("Coca Cola 2L", 650, 100, R.drawable.cocacola));

        listaFiltrada = new ArrayList<>(listaOriginal);
        adapter = new ProductoAdapter(this, listaFiltrada);
        lvProductos.setAdapter(adapter);

        etBuscar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filtrar(s.toString());
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        btnVentas.setOnClickListener(v -> startActivity(new Intent(ProductosActivity.this, VentasActivity.class)));
        btnApi.setOnClickListener(v -> startActivity(new Intent(ProductosActivity.this, ApiActivity.class)));
        btnCerrarSesion.setOnClickListener(v -> {
            startActivity(new Intent(ProductosActivity.this, LoginActivity.class));
            finish();
        });
    }

    private void filtrar(String texto) {
        listaFiltrada.clear();
        if (texto.isEmpty()) {
            listaFiltrada.addAll(listaOriginal);
        } else {
            for (Producto p : listaOriginal) {
                if (p.getNombre().toLowerCase().contains(texto.toLowerCase())) {
                    listaFiltrada.add(p);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }
}