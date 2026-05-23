package com.example.appventa;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class ApiActivity extends AppCompatActivity {

    private EditText etTituloCrear, etContenidoCrear;
    private EditText etIdEditar, etTituloEditar, etContenidoEditar;
    private Button btnCrear, btnActualizar, btnCargarPosts, btnVolver;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_api);

        // Inicializar vistas
        etTituloCrear = findViewById(R.id.etTituloCrear);
        etContenidoCrear = findViewById(R.id.etContenidoCrear);
        etIdEditar = findViewById(R.id.etIdEditar);
        etTituloEditar = findViewById(R.id.etTituloEditar);
        etContenidoEditar = findViewById(R.id.etContenidoEditar);
        btnCrear = findViewById(R.id.btnCrear);
        btnActualizar = findViewById(R.id.btnActualizar);
        btnCargarPosts = findViewById(R.id.btnCargarPosts);
        btnVolver = findViewById(R.id.btnVolver);

        apiService = new ApiService();


        btnCrear.setOnClickListener(v -> {
            String titulo = etTituloCrear.getText().toString().trim();
            String contenido = etContenidoCrear.getText().toString().trim();

            if (titulo.isEmpty() || contenido.isEmpty()) {
                Toast.makeText(this, "Complete título y contenido", Toast.LENGTH_SHORT).show();
                return;
            }

            apiService.setCallback(new ApiService.ApiCallback() {
                @Override
                public void onSuccess(String mensaje) {
                    Toast.makeText(ApiActivity.this, mensaje, Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onError(String error) {
                    Toast.makeText(ApiActivity.this, error, Toast.LENGTH_LONG).show();
                }

                @Override
                public void onPostsLoaded(List<Post> posts) {}

                @Override
                public void onPostCreated(Post post) {
                    Toast.makeText(ApiActivity.this, "Post creado con ID: " + post.getId(), Toast.LENGTH_SHORT).show();
                    limpiarCamposCrear();
                }

                @Override
                public void onPostUpdated(Post post) {}

                @Override
                public void onPostDeleted(int id) {}
            });

            apiService.crearPost(titulo, contenido);
        });

        // ============================================
        // 2. ACTUALIZAR POST
        // ============================================
        btnActualizar.setOnClickListener(v -> {
            String idStr = etIdEditar.getText().toString().trim();
            String titulo = etTituloEditar.getText().toString().trim();
            String contenido = etContenidoEditar.getText().toString().trim();

            if (idStr.isEmpty() || titulo.isEmpty() || contenido.isEmpty()) {
                Toast.makeText(this, "Complete ID, título y contenido", Toast.LENGTH_SHORT).show();
                return;
            }

            int id = Integer.parseInt(idStr);

            apiService.setCallback(new ApiService.ApiCallback() {
                @Override
                public void onSuccess(String mensaje) {
                    Toast.makeText(ApiActivity.this, mensaje, Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onError(String error) {
                    Toast.makeText(ApiActivity.this, error, Toast.LENGTH_LONG).show();
                }

                @Override
                public void onPostsLoaded(List<Post> posts) {}

                @Override
                public void onPostCreated(Post post) {}

                @Override
                public void onPostUpdated(Post post) {
                    Toast.makeText(ApiActivity.this, "Post actualizado", Toast.LENGTH_SHORT).show();
                    limpiarCamposEditar();
                }

                @Override
                public void onPostDeleted(int id) {}
            });

            apiService.actualizarPost(id, titulo, contenido);
        });

        // ============================================
        // 3. CARGAR POSTS - ABRE NUEVA PANTALLA
        // ============================================
        btnCargarPosts.setOnClickListener(v -> {
            Toast.makeText(this, "Cargando posts...", Toast.LENGTH_SHORT).show();

            apiService.setCallback(new ApiService.ApiCallback() {
                @Override
                public void onSuccess(String mensaje) {}

                @Override
                public void onError(String error) {
                    Toast.makeText(ApiActivity.this, error, Toast.LENGTH_LONG).show();
                }

                @Override
                public void onPostsLoaded(List<Post> posts) {
                    // Abrir nueva pantalla con la lista de posts
                    Intent intent = new Intent(ApiActivity.this, ListaPostsActivity.class);
                    intent.putExtra("lista_posts", (java.io.Serializable) posts);
                    startActivity(intent);
                }

                @Override
                public void onPostCreated(Post post) {}

                @Override
                public void onPostUpdated(Post post) {}

                @Override
                public void onPostDeleted(int id) {}
            });

            apiService.obtenerPosts();
        });

        // ============================================
        // 4. VOLVER
        // ============================================
        btnVolver.setOnClickListener(v -> {
            Intent intent = new Intent(ApiActivity.this, ProductosActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void limpiarCamposCrear() {
        etTituloCrear.setText("");
        etContenidoCrear.setText("");
    }

    private void limpiarCamposEditar() {
        etIdEditar.setText("");
        etTituloEditar.setText("");
        etContenidoEditar.setText("");
    }
}