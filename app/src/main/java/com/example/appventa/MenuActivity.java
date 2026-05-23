package com.example.appventa;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        TextView tvUsuario = findViewById(R.id.tvUsuario);
        Button btnProductos = findViewById(R.id.btnProductos);
        Button btnVentas = findViewById(R.id.btnVentas);
        Button btnCerrarSesion = findViewById(R.id.btnCerrarSesion);

        // Mostrar el usuario que inició sesión
        tvUsuario.setText("admin");

        btnProductos.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, ProductosActivity.class);
            startActivity(intent);
        });

        btnVentas.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, VentasActivity.class);
            startActivity(intent);
        });

        btnCerrarSesion.setOnClickListener(v -> {
            // Cerrar sesión y volver al login
            Intent intent = new Intent(MenuActivity.this, LoginActivity.class);
            startActivity(intent);
            finish(); // Cierra el menú
        });
    }
}
