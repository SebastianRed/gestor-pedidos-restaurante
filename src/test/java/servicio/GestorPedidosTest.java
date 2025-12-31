package servicio;

import org.junit.jupiter.api.Test;

class GestorPedidosTest {

    @Test
    void crearPedido_deberiaIniciarAbierto() {
        GestorPedidos gestor = new GestorPedidos();
        var pedido = gestor.crearPedido();
        assert(pedido.getEstado() == modelo.EstadoPedido.ABIERTO);
    }

    @Test
    void crearPedido_deberiaGenerarIdsConsecutivos() {
        GestorPedidos gestor = new GestorPedidos();
        var pedido1 = gestor.crearPedido();
        var pedido2 = gestor.crearPedido();
        assert(pedido2.getId() == pedido1.getId() + 1);
    }

    @Test
    void agregarProducto_pedidoAbierto_deberiaRetornarTrue() {
        GestorPedidos gestor = new GestorPedidos();
        var pedido = gestor.crearPedido();
        boolean result = gestor.agregarProducto(pedido.getId(), new modelo.Producto("Papas fritas", 1500));
        assert(result == true);
    }

    @Test
    void agregarProducto_pedidoCerrado_noDeberiaPermitir() {
        GestorPedidos gestor = new GestorPedidos();
        var pedido = gestor.crearPedido();
        gestor.agregarProducto(pedido.getId(), new modelo.Producto("Bebida", 1000));
        gestor.cerrarPedido(pedido.getId());
        boolean result = gestor.agregarProducto(pedido.getId(), new modelo.Producto("Papas fritas", 1500));
        assert(result == false);
    }

    @Test
    void cerrarPedido_sinProductos_noDeberiaPermitir() {
        GestorPedidos gestor = new GestorPedidos();
        var pedido = gestor.crearPedido();
        boolean result = gestor.cerrarPedido(pedido.getId());
        assert(result == false);
    }

    @Test
    void cerrarPedido_conProductos_deberiaCerrar() {
        GestorPedidos gestor = new GestorPedidos();
        var pedido = gestor.crearPedido();
        gestor.agregarProducto(pedido.getId(), new modelo.Producto("Papas fritas", 1500));
        boolean result = gestor.cerrarPedido(pedido.getId());
        assert(result == true);
    }

    @Test
    void cancelarPedido_abierto_deberiaCancelar() {
        GestorPedidos gestor = new GestorPedidos();
        var pedido = gestor.crearPedido();
        boolean result = gestor.cancelarPedido(pedido.getId());
        assert(result == true);
    }

    @Test
    void cancelarPedido_cerrado_noDeberiaPermitir() {
        GestorPedidos gestor = new GestorPedidos();
        var pedido = gestor.crearPedido();
        gestor.agregarProducto(pedido.getId(), new modelo.Producto("Bebida", 1000));
        gestor.cerrarPedido(pedido.getId());
        boolean result = gestor.cancelarPedido(pedido.getId());
        assert(result == false);
    }

    @Test
    void obtenerPedidosAbiertos_deberiaRetornarSoloAbiertos() {
        GestorPedidos gestor = new GestorPedidos();
        var pedido1 = gestor.crearPedido();
        var pedido2 = gestor.crearPedido();
        gestor.agregarProducto(pedido2.getId(), new modelo.Producto("Bebida", 1000));
        gestor.cerrarPedido(pedido2.getId());
        var abiertos = gestor.obtenerPedidosAbiertos();
        assert(abiertos.size() == 1);
        assert(abiertos.get(0).getId() == pedido1.getId());
    }

    @Test
    void calcularTotal_deberiaSerSumaDePrecios() {
        GestorPedidos gestor = new GestorPedidos();
        var pedido = gestor.crearPedido();
        gestor.agregarProducto(pedido.getId(), new modelo.Producto("Papas fritas", 1500));
        gestor.agregarProducto(pedido.getId(), new modelo.Producto("Bebida", 1000));
        assert(pedido.calcularTotal() == 2500);
    }
}