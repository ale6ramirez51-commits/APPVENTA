package com.example.appventa;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import android.widget.Button;
import java.util.List;
import android.content.Context;

public class PostAdapter extends BaseAdapter {
    private Context context;
    private List<Post> posts;
    private OnPostActionListener listener;

    public interface OnPostActionListener {
        void onEditar(Post post);
        void onEliminar(Post post);
    }

    public PostAdapter(Context context, List<Post> posts, OnPostActionListener listener) {
        this.context = context;
        this.posts = posts;
        this.listener = listener;
    }

    public void actualizarLista(List<Post> nuevosPosts) {
        this.posts = nuevosPosts;
        notifyDataSetChanged();
    }

    public void agregarPost(Post post) {
        this.posts.add(0, post);
        notifyDataSetChanged();
    }

    public void actualizarPost(Post post) {
        for (int i = 0; i < posts.size(); i++) {
            if (posts.get(i).getId() == post.getId()) {
                posts.set(i, post);
                break;
            }
        }
        notifyDataSetChanged();
    }

    public void eliminarPost(int id) {
        for (int i = 0; i < posts.size(); i++) {
            if (posts.get(i).getId() == id) {
                posts.remove(i);
                break;
            }
        }
        notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return posts.size();
    }

    @Override
    public Object getItem(int i) {
        return posts.get(i);
    }

    @Override
    public long getItemId(int i) {
        return posts.get(i).getId();
    }

    @Override
    public View getView(int i, View view, ViewGroup parent) {
        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_post, parent, false);
        }

        TextView tvId = view.findViewById(R.id.tvPostId);
        TextView tvTitulo = view.findViewById(R.id.tvPostTitulo);
        TextView tvContenido = view.findViewById(R.id.tvPostContenido);
        Button btnEditar = view.findViewById(R.id.btnEditarPost);
        Button btnEliminar = view.findViewById(R.id.btnEliminarPost);

        Post post = posts.get(i);

        tvId.setText("ID: " + post.getId());
        tvTitulo.setText(post.getTitle());
        tvContenido.setText(post.getBody());

        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onEditar(post);
                }
            }
        });

        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onEliminar(post);
                }
            }
        });

        return view;
    }
}