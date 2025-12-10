package com.example.FastFood.Model;

public class HistorialOperacion {
    private String tipoOperacion; // "CREAR", "CANCELAR", "DESPACHAR"
    private Pedido pedidoAntes;
    private Pedido pedidoDespues;

    public HistorialOperacion(String tipoOperacion, Pedido pedidoAntes, Pedido pedidoDespues) {
        this.tipoOperacion = tipoOperacion;
        this.pedidoAntes = pedidoAntes;
        this.pedidoDespues = pedidoDespues;
    }

    // Getters
    public String getTipoOperacion() {
        return tipoOperacion;
    }

    public Pedido getPedidoAntes() {
        return pedidoAntes;
    }

    public Pedido getPedidoDespues() {
        return pedidoDespues;
    }
}
