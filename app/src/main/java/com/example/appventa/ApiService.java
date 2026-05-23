package com.example.appventa;

import android.os.Handler;
import android.os.Looper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import okhttp3.*;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class ApiService {
    private static final String BASE_URL = "https://jsonplaceholder.typicode.com/";
    private final OkHttpClient client;
    private final Gson gson;
    private Handler mainHandler;
    private ApiCallback callback;

    public interface ApiCallback {
        void onSuccess(String mensaje);
        void onError(String error);
        void onPostsLoaded(List<Post> posts);
        void onPostCreated(Post post);
        void onPostUpdated(Post post);
        void onPostDeleted(int id);
    }

    public ApiService() {
        client = new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .build();
        gson = new Gson();
        mainHandler = new Handler(Looper.getMainLooper());
    }

    public void setCallback(ApiCallback callback) {
        this.callback = callback;
    }

    public void obtenerPosts() {
        String url = BASE_URL + "posts";
        Request request = new Request.Builder().url(url).get().build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                if (callback != null) {
                    mainHandler.post(() -> callback.onError("Error: " + e.getMessage()));
                }
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    String json = response.body().string();
                    Type type = new TypeToken<List<Post>>(){}.getType();
                    List<Post> posts = gson.fromJson(json, type);
                    if (callback != null) {
                        mainHandler.post(() -> callback.onPostsLoaded(posts));
                    }
                } else {
                    if (callback != null) {
                        mainHandler.post(() -> callback.onError("Error: " + response.code()));
                    }
                }
            }
        });
    }

    public void crearPost(String titulo, String contenido) {
        String url = BASE_URL + "posts";
        Post nuevoPost = new Post(1, titulo, contenido);
        String json = gson.toJson(nuevoPost);

        RequestBody body = RequestBody.create(json, MediaType.parse("application/json"));
        Request request = new Request.Builder().url(url).post(body).build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                if (callback != null) {
                    mainHandler.post(() -> callback.onError("Error: " + e.getMessage()));
                }
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    String jsonResponse = response.body().string();
                    Post postCreado = gson.fromJson(jsonResponse, Post.class);
                    if (callback != null) {
                        mainHandler.post(() -> callback.onPostCreated(postCreado));
                    }
                } else {
                    if (callback != null) {
                        mainHandler.post(() -> callback.onError("Error: " + response.code()));
                    }
                }
            }
        });
    }

    public void actualizarPost(int id, String titulo, String contenido) {
        String url = BASE_URL + "posts/" + id;
        Post postActualizado = new Post(1, titulo, contenido);
        postActualizado.setId(id);
        String json = gson.toJson(postActualizado);

        RequestBody body = RequestBody.create(json, MediaType.parse("application/json"));
        Request request = new Request.Builder().url(url).put(body).build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                if (callback != null) {
                    mainHandler.post(() -> callback.onError("Error: " + e.getMessage()));
                }
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    String jsonResponse = response.body().string();
                    Post postActualizado = gson.fromJson(jsonResponse, Post.class);
                    if (callback != null) {
                        mainHandler.post(() -> callback.onPostUpdated(postActualizado));
                    }
                } else {
                    if (callback != null) {
                        mainHandler.post(() -> callback.onError("Error: " + response.code()));
                    }
                }
            }
        });
    }

    public void eliminarPost(int id) {
        String url = BASE_URL + "posts/" + id;
        Request request = new Request.Builder().url(url).delete().build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                if (callback != null) {
                    mainHandler.post(() -> callback.onError("Error: " + e.getMessage()));
                }
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    if (callback != null) {
                        mainHandler.post(() -> callback.onPostDeleted(id));
                    }
                } else {
                    if (callback != null) {
                        mainHandler.post(() -> callback.onError("Error: " + response.code()));
                    }
                }
            }
        });
    }
}