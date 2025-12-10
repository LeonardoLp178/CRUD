package com.example.FastFood.Service;

import com.example.FastFood.DataStructures.HistorialStack;
import com.example.FastFood.DataStructures.Node;
import com.example.FastFood.DataStructures.PedidoQueue;
import com.example.FastFood.DataStructures.SinglyLinkedList;
import com.example.FastFood.Model.HistorialOperacion;
import com.example.FastFood.Model.Pedido;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    private final SinglyLinkedList listaPedidos;
    private final PedidoQueue colaPedidosPendientes;
    private final HistorialStack historialOperaciones;
    private int nextId;

    public PedidoService() {
        this.listaPedidos = new SinglyLinkedList();
        this.colaPedidosPendientes = new PedidoQueue();
        this.historialOperaciones = new HistorialStack();
        this.nextId = 1;
    }

    // 4.1. Registrar un nuevo pedido
    public Pedido registrarPedido(Pedido nuevoPedido) {
        // Asignar ID y estado inicial
        nuevoPedido.setId(nextId++);
        nuevoPedido.setEstado("REGISTRADO");

        // 1. Insertarlo en la lista principal
        listaPedidos.add(nuevoPedido);

        // 2. Encolarlo en la cola de pendientes
        colaPedidosPendientes.enqueue(nuevoPedido);

        // 3. Registrar la operación en la pila de historial
        // En "CREAR", el estado antes es nulo (no existía)
        historialOperaciones.push(new HistorialOperacion("CREAR", null, nuevoPedido.deepCopy()));

        return nuevoPedido;
    }

    // 4.2. Listar todos los pedidos
    public Pedido[] listarTodos() {
        return listaPedidos.toArray();
    }

    // 4.3. Consultar un pedido por id
    public Pedido buscarPorId(int id) {
        return listaPedidos.findById(id);
    }

    // 4.4. Cancelar un pedido por id
    public Pedido cancelarPedido(int id) {
        Pedido pedido = listaPedidos.findById(id);
        if (pedido == null) {
            return null;
        }

        if (pedido.getEstado().equals("CANCELADO") || pedido.getEstado().equals("DESPACHADO")) {
            // Ya está cancelado o despachado, no se puede cancelar de nuevo
            return pedido;
        }

        // Guardar el estado antes de la modificación
        Pedido pedidoAntes = pedido.deepCopy();

        // 1. Cambiar estado en la lista principal
        pedido.setEstado("CANCELADO");

        // 2. Eliminar de la cola de pendientes (si estaba allí)
        colaPedidosPendientes.removeById(id);

        // 3. Registrar la operación en la pila de historial
        historialOperaciones.push(new HistorialOperacion("CANCELAR", pedidoAntes, pedido.deepCopy()));

        return pedido;
    }

    // 4.5. Despachar el siguiente pedido (uso de Queue)
    public Pedido despacharSiguiente() {
        if (colaPedidosPendientes.isEmpty()) {
            return null; // No hay pedidos pendientes
        }

        // 1. Sacar el siguiente pedido de la cola
        Pedido pedidoDesencolado = colaPedidosPendientes.dequeue();

        // El pedido desencolado es una referencia al objeto en la lista principal
        // y su estado debería ser "REGISTRADO" o "EN_PREPARACION".
        // OJO: Si la lista principal es SingleLinkedList, el objeto Pedido en la cola
        // es la misma instancia que en la lista, por lo que cambiar el estado aquí
        // lo cambia también en la lista (¡el truco de trabajar en memoria!)

        // Guardar el estado antes de la modificación
        Pedido pedidoAntes = pedidoDesencolado.deepCopy();

        // 2. Cambiar su estado
        pedidoDesencolado.setEstado("DESPACHADO");

        // 3. Registrar la operación en la pila de historial
        historialOperaciones.push(new HistorialOperacion("DESPACHAR", pedidoAntes, pedidoDesencolado.deepCopy()));

        return pedidoDesencolado;
    }

    // 4.6. Obtener estadísticas de pedidos
    public PedidoStats obtenerEstadisticas() {
        PedidoStats stats = new PedidoStats();

        stats.totalPedidos = listaPedidos.size();
        stats.totalMonto = calcularMontoTotalRecursivo(listaPedidos.getHead());

        // Recorrer la lista para contar estados
        for (Pedido p : listaPedidos.toArray()) {
            switch (p.getEstado()) {
                case "REGISTRADO":
                    stats.totalRegistrados++;
                    break;
                case "DESPACHADO":
                    stats.totalDespachados++;
                    break;
                case "CANCELADO":
                    stats.totalCancelados++;
                    break;
                // "EN_PREPARACION" se podría incluir si se usa
            }
        }
        return stats;
    }

    // 4.7. Cálculo recursivo del monto total
    public double calcularMontoTotalRecursivo() {
        return calcularMontoTotalRecursivo(listaPedidos.getHead());
    }

    // Metodo recursivo auxiliar
    private double calcularMontoTotalRecursivo(Node<Pedido> current) {
        if (current == null) {
            return 0.0;
        }
        // Monto del nodo actual + (llamada recursiva con el siguiente nodo)
        return current.getData().getMonto() + calcularMontoTotalRecursivo(current.getNext());
    }

    // Clase interna para manejar las estadísticas (puede ir en un DTO aparte)
    public static class PedidoStats {
        public int totalPedidos;
        public double totalMonto;
        public int totalRegistrados;
        public int totalDespachados;
        public int totalCancelados;
    }

    // 4.8. Rollback de la última operación
    public HistorialOperacion rollback() {
        if (historialOperaciones.isEmpty()) {
            return null; // No hay operaciones para revertir
        }

        HistorialOperacion ultimaOp = historialOperaciones.pop();

        String tipoOp = ultimaOp.getTipoOperacion();
        Pedido pedidoDespues = ultimaOp.getPedidoDespues();
        Pedido pedidoAntes = ultimaOp.getPedidoAntes();

        Pedido pedidoActualEnLista = listaPedidos.findById(pedidoDespues.getId());

        switch (tipoOp) {
            case "CREAR":
                // 1. Eliminar de la lista principal (el pedido Despues)
                listaPedidos.removeById(pedidoDespues.getId());
                // 2. Eliminar de la cola (si el pedido estaba "REGISTRADO")
                colaPedidosPendientes.removeById(pedidoDespues.getId());
                // El estado original (Antes) es null, no hay que hacer nada más.
                break;

            case "CANCELAR":
            case "DESPACHAR":
                // Se revierte a la información de 'pedidoAntes'

                // 1. Actualizar el pedido en la lista principal (¡usando la referencia!)
                if (pedidoActualEnLista != null) {
                    pedidoActualEnLista.setEstado(pedidoAntes.getEstado());
                } else {
                    // Caso extremo: el pedido fue borrado de la lista, pero la especificación dice NO borrar.
                    // Si se permitiera borrar, aquí habría que re-agregar el pedidoAntes a la lista.
                }

                // 2. Revertir cambios en la cola
                if (tipoOp.equals("DESPACHAR")) {
                    // Si se revierte un DESPACHAR, el estado anterior era "REGISTRADO" o "EN_PREPARACION"
                    // y debe volver a la cola (FIFO - al final)
                    if (pedidoAntes.getEstado().equals("REGISTRADO") || pedidoAntes.getEstado().equals("EN_PREPARACION")) {
                        // Re-encolar (el objeto encolado es la misma referencia que está en la lista)
                        colaPedidosPendientes.enqueue(pedidoActualEnLista);
                    }
                } else if (tipoOp.equals("CANCELAR")) {
                    // Si se revierte un CANCELAR, el estado anterior puede haber sido "REGISTRADO"
                    // si vuelve a un estado "REGISTRADO", debe volver a la cola.
                    if (pedidoAntes.getEstado().equals("REGISTRADO")) {
                        colaPedidosPendientes.enqueue(pedidoActualEnLista);
                    }
                }
                break;
        }

        // La operación revertida es la que se devuelve.
        return ultimaOp;
    }
}
