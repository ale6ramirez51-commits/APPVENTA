package com.example.appventa;

public class Producto {
    private String nombre;
    private int precio;
    private int cantidad;
    private int imagenResId;

    public Producto(String nombre, int precio, int cantidad, int imagenResId) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.imagenResId = imagenResId;
    }

    public String getNombre() { return nombre; }
    public int getPrecio() { return precio; }
    public int getCantidad() { return cantidad; }
    public int getImagenResId() { return imagenResId; }
}
