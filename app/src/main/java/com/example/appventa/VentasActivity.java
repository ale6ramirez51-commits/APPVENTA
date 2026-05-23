package com.example.appventa;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class VentasActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ventas);

        TextView tvTotalVentas = findViewById(R.id.tvTotalVentas);
        TextView tvEfectivoVentas = findViewById(R.id.tvEfectivoVentas);
        TextView tvTotalCanceladas = findViewById(R.id.tvTotalCanceladas);
        TextView tvEfectivoCancelado = findViewById(R.id.tvEfectivoCancelado);

        tvTotalVentas.setText("Total de ventas: 14");
        tvEfectivoVentas.setText("Efectivo: $5,000");
        tvTotalCanceladas.setText("Total de ventas canceladas: 0");
        tvEfectivoCancelado.setText("Efectivo: $3,000");
    }
}
