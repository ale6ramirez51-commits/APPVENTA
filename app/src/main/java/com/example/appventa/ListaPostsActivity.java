package com.example.appventa;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class ListaPostsActivity extends AppCompatActivity implements PostAdapter.OnPostActionListener {

    private ListView lvPosts;
    private Button btnVolver;
    private PostAdapter postAdapter;
    private List<Post> listaPosts;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_posts);

        lvPosts = findViewById(R.id.lvPostsLista);
        btnVolver = findViewById(R.id.btnVolverLista);

        listaPosts = new ArrayList<>();

        // Recibir la lista de posts enviada desde ApiActivity
        if (getIntent().hasExtra("lista_posts")) {
            listaPosts = (List<Post>) getIntent().getSerializableExtra("lista_posts");
        }

        postAdapter = new PostAdapter(this, listaPosts, this);
        lvPosts.setAdapter(postAdapter);

        // Botón volver
        btnVolver.setOnClickListener(v -> {
            finish(); // Cierra esta pantalla y vuelve a la anterior
        });
    }

    @Override
    public void onEditar(Post post) {
        // Enviar el post a editar a ApiActivity
        getIntent().putExtra("post_editar", post);
        setResult(RESULT_OK, getIntent());
        finish(); // Cierra esta pantalla y vuelve para editar
    }

    @Override
    public void onEliminar(Post post) {
        // Crear servicio para eliminar
        apiService = new ApiService();
        apiService.setCallback(new ApiService.ApiCallback() {
            @Override
            public void onSuccess(String mensaje) {
                Toast.makeText(ListaPostsActivity.this, mensaje, Toast.LENGTH_SHORT).show();
                // Eliminar de la lista local
                listaPosts.remove(post);
                postAdapter.actualizarLista(listaPosts);
            }

            @Override
            public void onError(String error) {
                Toast.makeText(ListaPostsActivity.this, error, Toast.LENGTH_LONG).show();
            }

            @Override
            public void onPostsLoaded(List<Post> posts) {}

            @Override
            public void onPostCreated(Post post) {}

            @Override
            public void onPostUpdated(Post post) {}

            @Override
            public void onPostDeleted(int id) {
                Toast.makeText(ListaPostsActivity.this, "Post eliminado", Toast.LENGTH_SHORT).show();
                // Eliminar de la lista local
                for (int i = 0; i < listaPosts.size(); i++) {
                    if (listaPosts.get(i).getId() == id) {
                        listaPosts.remove(i);
                        break;
                    }
                }
                postAdapter.actualizarLista(listaPosts);
            }
        });
        apiService.eliminarPost(post.getId());
    }
}
