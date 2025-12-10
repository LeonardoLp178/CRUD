package com.example.FastFood.Controller;

import com.example.FastFood.Model.HistorialOperacion;
import com.example.FastFood.Model.Pedido;
import com.example.FastFood.Service.PedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // --- 4.1. Registrar un nuevo pedido ---
    @PostMapping
    public ResponseEntity<?> registrarPedido(@RequestBody Pedido pedidoRequest) {
        // Validaciones básicas
        if (pedidoRequest.getNombreCliente() == null || pedidoRequest.getNombreCliente().trim().isEmpty() ||
                pedidoRequest.getDescripcion() == null || pedidoRequest.getDescripcion().trim().isEmpty() ||
                pedidoRequest.getMonto() <= 0) {

            // Usamos un Map para devolver el mensaje de error de forma clara
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Datos de pedido inválidos");
            errorResponse.put("detalle", "El nombre del cliente, la descripción y el monto (>0) son obligatorios.");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }

        Pedido nuevoPedido = pedidoService.registrarPedido(pedidoRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoPedido);
    }

    // --- 4.2. Listar todos los pedidos ---
    @GetMapping
    public ResponseEntity<Pedido[]> listarTodos() {
        Pedido[] pedidos = pedidoService.listarTodos();
        return ResponseEntity.ok(pedidos);
    }

    // --- 4.3. Consultar un pedido por id ---
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable int id) {
        Pedido pedido = pedidoService.buscarPorId(id);
        if (pedido == null) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Pedido no encontrado");
            errorResponse.put("mensaje", "No se encontró ningún pedido con el ID: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }
        return ResponseEntity.ok(pedido);
    }

    // --- 4.4. Cancelar un pedido por id ---
    @DeleteMapping("/{id}")
    public ResponseEntity<?> cancelarPedido(@PathVariable int id) {
        Pedido pedidoCancelado = pedidoService.cancelarPedido(id);

        if (pedidoCancelado == null) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Pedido no encontrado");
            errorResponse.put("mensaje", "No se encontró ningún pedido con el ID: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }

        Map<String, Object> successResponse = new HashMap<>();
        successResponse.put("mensaje", "Pedido cancelado correctamente");
        successResponse.put("pedido", pedidoCancelado);

        return ResponseEntity.ok(successResponse);
    }

    // --- 4.5. Despachar el siguiente pedido (uso de Queue) ---
    @PostMapping("/despachar")
    public ResponseEntity<?> despacharSiguiente() {
        Pedido pedidoDespachado = pedidoService.despacharSiguiente();

        if (pedidoDespachado == null) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Cola vacía");
            errorResponse.put("mensaje", "No hay pedidos en la cola para despachar.");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse); // 409 Conflict o 400 Bad Request
        }

        Map<String, Object> successResponse = new HashMap<>();
        successResponse.put("mensaje", "Pedido despachado correctamente");
        successResponse.put("pedido", pedidoDespachado);

        return ResponseEntity.ok(successResponse);
    }

    // --- 4.6. Obtener estadísticas de pedidos ---
    @GetMapping("/estadisticas")
    public ResponseEntity<PedidoService.PedidoStats> obtenerEstadisticas() {
        PedidoService.PedidoStats stats = pedidoService.obtenerEstadisticas();
        return ResponseEntity.ok(stats);
    }

    // --- 4.7. Cálculo recursivo del monto total ---
    @GetMapping("/total-recursivo")
    public ResponseEntity<Map<String, Double>> calcularTotalRecursivo() {
        double total = pedidoService.calcularMontoTotalRecursivo();
        Map<String, Double> response = new HashMap<>();
        response.put("totalMontoRecursivo", total);
        return ResponseEntity.ok(response);
    }

    // --- 4.8. Rollback de la última operación (uso de Stack) ---
    @PostMapping("/rollback")
    public ResponseEntity<?> rollbackUltimaOperacion() {
        HistorialOperacion opRevertida = pedidoService.rollback();

        if (opRevertida == null) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Pila de historial vacía");
            errorResponse.put("mensaje", "No hay operaciones para revertir.");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse); // 409 Conflict
        }

        // El pedido que queda como resultado final después del rollback
        Pedido pedidoFinal = pedidoService.buscarPorId(opRevertida.getPedidoDespues().getId());

        Map<String, Object> successResponse = new HashMap<>();
        successResponse.put("mensaje", "Rollback realizado correctamente");
        successResponse.put("operacionRevertida", opRevertida.getTipoOperacion());
        successResponse.put("pedido", (opRevertida.getTipoOperacion().equals("CREAR") ? null : pedidoFinal)); // Si fue CREAR, el pedido ya no existe.

        return ResponseEntity.ok(successResponse);
    }
}
