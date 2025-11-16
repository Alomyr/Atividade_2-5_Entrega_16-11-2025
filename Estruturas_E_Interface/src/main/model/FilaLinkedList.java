package Estruturas_E_Interface.model;

import Estruturas_E_Interface.service.Fila;
import java.util.LinkedList;
import java.util.Queue;

public class FilaLinkedList<T> implements Fila<T> {
    private Queue<T> fila;

    public FilaLinkedList() {
        fila = new LinkedList<>();
    }

    @Override
    public void enfileirar(T obj) {
        fila.add(obj);
    }

    @Override
    public T desenfileirar() {
        return fila.poll(); // retorna null se a fila estiver vazia
    }

    @Override
    public int tamanho() {
        return fila.size();
    }
}
