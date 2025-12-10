package com.example.FastFood.DataStructures;

import com.example.FastFood.Model.Pedido;

public class PedidoQueue {
    private Node<Pedido> front;
    private Node<Pedido> rear;

    public PedidoQueue() {
        this.front = null;
        this.rear = null;
    }

    // 3.2. Operación: Encolar (Agregar al final)
    public void enqueue(Pedido pedido) {
        Node<Pedido> newNode = new Node<>(pedido);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.setNext(newNode);
            rear = newNode;
        }
    }

    // Metodo auxiliar para buscar un pedido en la cola y retornarlo
    public Pedido findById(int id) {
        Node<Pedido> current = front;
        while (current != null) {
            if (current.getData().getId() == id) {
                return current.getData();
            }
            current = current.getNext();
        }
        return null;
    }

    // Metodo auxiliar para eliminar un pedido de CUALQUIER lugar de la cola (necesario para Cancelar)
    public boolean removeById(int id) {
        if (isEmpty()) return false;

        // Caso 1: El elemento es el front
        if (front.getData().getId() == id) {
            dequeue(); // Desencolamos
            return true;
        }

        // Caso 2: El elemento está en medio o es el rear
        Node<Pedido> current = front;
        while (current.getNext() != null) {
            if (current.getNext().getData().getId() == id) {
                current.setNext(current.getNext().getNext());
                // Si el elemento eliminado era el rear, actualizamos el rear
                if (current.getNext() == null) {
                    rear = current;
                }
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    // 3.2. Operación: Desencolar (Eliminar del frente)
    public Pedido dequeue() {
        if (isEmpty()) {
            return null;
        }
        Pedido data = front.getData();
        front = front.getNext();
        if (front == null) { // Si se vació la cola
            rear = null;
        }
        return data;
    }

    // 3.2. Operación: Verificar si está vacía
    public boolean isEmpty() {
        return front == null;
    }
}
