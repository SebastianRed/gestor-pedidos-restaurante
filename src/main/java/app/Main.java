package app;

import java.util.Scanner;

import modelo.Producto;
import servicio.GestorPedidos;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorPedidos gestor = new GestorPedidos();

        while (true) {
            System.out.println("\n=== Gestor de Pedidos (Restaurante) ===");
            System.out.println("1) Crear pedido");
            System.out.println("2) Agregar producto a pedido");
            System.out.println("3) Cerrar pedido");
            System.out.println("4) Cancelar pedido");
            System.out.println("5) Listar pedidos abiertos");
            System.out.println("0) Salir");
            System.out.print("Opción: ");

            String op = sc.nextLine().trim();

            switch (op) {
                case "1" -> {
                    var p = gestor.crearPedido();
                    System.out.println("Pedido creado con ID: " + p.getId());
                }
                case "2" -> {
                    System.out.print("ID pedido: ");
                    int id = Integer.parseInt(sc.nextLine().trim());

                    System.out.print("Nombre producto: ");
                    String nombre = sc.nextLine().trim();

                    System.out.print("Precio (CLP): ");
                    int precio = Integer.parseInt(sc.nextLine().trim());

                    boolean ok = gestor.agregarProducto(id, new Producto(nombre, precio));
                    System.out.println(ok ? "Producto agregado." : "No se pudo agregar (pedido no existe o no está abierto).");
                }
                case "3" -> {
                    System.out.print("ID pedido: ");
                    int id = Integer.parseInt(sc.nextLine().trim());
                    boolean ok = gestor.cerrarPedido(id);
                    System.out.println(ok ? "Pedido cerrado." : "No se pudo cerrar (ver reglas).");
                }
                case "4" -> {
                    System.out.print("ID pedido: ");
                    int id = Integer.parseInt(sc.nextLine().trim());
                    boolean ok = gestor.cancelarPedido(id);
                    System.out.println(ok ? "Pedido cancelado." : "No se pudo cancelar (ver reglas).");
                }
                case "5" -> {
                    var abiertos = gestor.obtenerPedidosAbiertos();
                    System.out.println("Pedidos abiertos: " + abiertos.size());
                    for (var p : abiertos) {
                        System.out.println("- ID " + p.getId() + " | Total: " + p.calcularTotal());
                    }
                }
                case "0" -> {
                    System.out.println("Saliendo...");
                    return;
                }
                default -> System.out.println("Opción inválida.");
            }
        }
    }
}