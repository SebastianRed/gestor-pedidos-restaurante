package servicio;

import java.util.ArrayList;
import java.util.List;

import modelo.Pedido;
import modelo.Producto;

public class GestorPedidos {

    private List<Pedido> pedidos;
    private int ultimoId;

    public GestorPedidos() {
        this.pedidos = new ArrayList<>();
        this.ultimoId = 0;
    }

    public Pedido crearPedido() {
        this.ultimoId++;
        Pedido pedido = new Pedido(this.ultimoId);
        pedidos.add(pedido);
        return pedido;
    }

    public boolean agregarProducto(int idPedido, Producto producto) {
        Pedido pedido = buscarPorId(idPedido);
        if (pedido != null) {
            try {
                pedido.agregarProducto(producto);
                return true;
            } catch (IllegalStateException e) {
                return false;
            }
        }
        return false;
    }

    public boolean cerrarPedido(int idPedido) {
        Pedido pedido = buscarPorId(idPedido);
        if (pedido != null) {
            try {
                pedido.cerrar();
                return true;
            } catch (IllegalStateException e) {
                return false;
            }
        }
        return false;
    }

    public boolean cancelarPedido(int idPedido) {
        Pedido pedido = buscarPorId(idPedido);
        if (pedido != null) {
            try {
                pedido.cancelar();
                return true;
            } catch (IllegalStateException e) {
                return false;
            }
        }
        return false;
    }

    public List<Pedido> obtenerPedidosAbiertos() {
        List<Pedido> abiertos = new ArrayList<>();
        for (Pedido p : pedidos) {
            if (p.getEstado() == modelo.EstadoPedido.ABIERTO) {
                abiertos.add(p);
            }
        }
        return abiertos;
    }

    public List<Pedido> obtenerTodos() {
        return List.copyOf(pedidos);
    }

    private Pedido buscarPorId(int idPedido) {
        for (Pedido p : pedidos) {
            if (p.getId() == idPedido) {
                return p;
            }
        }
        return null;
    }
}