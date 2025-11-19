package model;

import interfaces.Producto;

public class Electronico implements Producto {
    private String nombre;
    private double precio;

    public Electronico(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public double getPrecio() {
        return precio;
    }
}
