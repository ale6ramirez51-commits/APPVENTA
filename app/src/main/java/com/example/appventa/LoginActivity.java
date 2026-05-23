package com.example.appventa;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etUsuario = findViewById(R.id.etUsuario);
        EditText etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnIniciarSesion);
        TextView tvMensaje = findViewById(R.id.tvMensaje);

        btnLogin.setOnClickListener(v -> {
            String user = etUsuario.getText().toString();
            String pass = etPassword.getText().toString();

            if (user.equals("admin") && pass.equals("1234")) {
                Intent intent = new Intent(LoginActivity.this, ProductosActivity.class);
                startActivity(intent);
                finish();
            } else {
                tvMensaje.setText("Usuario o contraseña incorrectos");
            }
        });
    }
}