package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido {

    private int id;
    private List<Producto> productos;
    private EstadoPedido estado;

    public Pedido(int id) {
        this.id = id;
        this.productos = new ArrayList<>();
        this.estado = EstadoPedido.ABIERTO;
    }

    public int getId() {
        return id;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public List<Producto> getProductos() {
        return Collections.unmodifiableList(productos);
    }

    public void agregarProducto(Producto producto) {
        if (estado != EstadoPedido.ABIERTO) {
            throw new IllegalStateException("No se pueden agregar productos a un pedido que no está abierto.");
        }
        productos.add(producto);
    }

    public boolean tieneProductos() {
        return !productos.isEmpty();
    }

    public int calcularTotal() {
        int total = 0;
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        return total;
    }

    public void cerrar() {
        if (estado == EstadoPedido.ABIERTO) {
            if (productos.isEmpty()) {
                throw new IllegalStateException("No se puede cerrar un pedido sin productos.");
            }
            estado = EstadoPedido.CERRADO;
        } else {
            throw new IllegalStateException("Solo se pueden cerrar pedidos que están abiertos.");
        }
    }

    public void cancelar() {
        if (estado == EstadoPedido.ABIERTO) {
            estado = EstadoPedido.CANCELADO;
        } else {
            throw new IllegalStateException("Solo se pueden cancelar pedidos que están abiertos.");
        }
    }
}