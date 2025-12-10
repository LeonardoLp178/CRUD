package com.example.FastFood.DataStructures;

import com.example.FastFood.Model.HistorialOperacion;

public class HistorialStack {
    private Node<HistorialOperacion> top;

    public HistorialStack() {
        this.top = null;
    }

    // 3.3. Operación: Apilar (Agregar al tope)
    public void push(HistorialOperacion op) {
        Node<HistorialOperacion> newNode = new Node<>(op);
        newNode.setNext(top);
        top = newNode;
    }

    // 3.3. Operación: Desapilar (Quitar del tope)
    public HistorialOperacion pop() {
        if (isEmpty()) {
            return null;
        }
        HistorialOperacion data = top.getData();
        top = top.getNext();
        return data;
    }

    // 3.3. Operación: Verificar si está vacía
    public boolean isEmpty() {
        return top == null;
    }
}