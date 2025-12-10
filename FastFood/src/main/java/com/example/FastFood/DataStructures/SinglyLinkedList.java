package com.example.FastFood.DataStructures;

import com.example.FastFood.Model.Pedido;

public class SinglyLinkedList {
    private Node<Pedido> head;
    private int size;

    public SinglyLinkedList() {
        this.head = null;
        this.size = 0;
    }

    // 3.1. Operación: Agregar al final
    public void add(Pedido pedido) {
        Node<Pedido> newNode = new Node<>(pedido);
        if (head == null) {
            head = newNode;
        } else {
            Node<Pedido> current = head;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            current.setNext(newNode);
        }
        size++;
    }

    // 3.1. Operación: Buscar por id
    public Pedido findById(int id) {
        Node<Pedido> current = head;
        while (current != null) {
            if (current.getData().getId() == id) {
                return current.getData();
            }
            current = current.getNext();
        }
        return null; // No encontrado
    }

    // Metodo de apoyo para obtener el nodo (no el Pedido) por ID
    public Node<Pedido> findNodeById(int id) {
        Node<Pedido> current = head;
        while (current != null) {
            if (current.getData().getId() == id) {
                return current;
            }
            current = current.getNext();
        }
        return null; // No encontrado
    }

    // 3.1. Operación: Eliminar por id (NO ES OBLIGATORIO BORRAR EL NODO, PERO ESTÁ BIEN INCLUIRLO)
    // En este proyecto, se usa más para "CREAR" en el Rollback.
    public boolean removeById(int id) {
        if (head == null) return false;

        if (head.getData().getId() == id) {
            head = head.getNext();
            size--;
            return true;
        }

        Node<Pedido> current = head;
        while (current.getNext() != null) {
            if (current.getNext().getData().getId() == id) {
                current.setNext(current.getNext().getNext());
                size--;
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    // 3.1. Operación: Número de elementos
    public int size() {
        return size;
    }

    // 3.1. Operación: metodo para recorrer los pedidos (retorna un arreglo simple)
    public Pedido[] toArray() {
        Pedido[] pedidosArray = new Pedido[size];
        Node<Pedido> current = head;
        int index = 0;
        while (current != null) {
            pedidosArray[index++] = current.getData();
            current = current.getNext();
        }
        return pedidosArray;
    }

    // Getter para el head (necesario para el cálculo recursivo)
    public Node<Pedido> getHead() {
        return head;
    }
}