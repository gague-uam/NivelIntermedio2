package model;

import interfaces.Producto;
import java.util.List;
import java.util.ArrayList;

public class Inventario {

    public List<Producto> productos;

    public Inventario() {
        this.productos = new ArrayList<>();
    }

    public void agregar (Producto producto) {
        productos.add(producto);
    }

    public List<Producto> getProductos() {
        return productos;
    }
}
