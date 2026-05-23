package com.example.appventa;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;
import android.content.Context;

public class ProductoAdapter extends BaseAdapter {
    private Context context;
    private List<Producto> productos;

    public ProductoAdapter(Context context, List<Producto> productos) {
        this.context = context;
        this.productos = productos;
    }

    @Override
    public int getCount() { return productos.size(); }

    @Override
    public Object getItem(int i) { return productos.get(i); }

    @Override
    public long getItemId(int i) { return i; }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_producto, viewGroup, false);
        }

        ImageView ivImagen = view.findViewById(R.id.ivProductoImagen);
        TextView tvNombre = view.findViewById(R.id.tvProductoNombre);
        TextView tvPrecio = view.findViewById(R.id.tvProductoPrecio);
        TextView tvCantidad = view.findViewById(R.id.tvProductoCantidad);

        Producto p = productos.get(i);

        tvNombre.setText(p.getNombre());
        tvPrecio.setText("Precio: $" + p.getPrecio());
        tvCantidad.setText("Cantidad: " + p.getCantidad());
        ivImagen.setImageResource(p.getImagenResId());

        return view;
    }
}
