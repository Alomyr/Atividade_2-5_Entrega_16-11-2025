package Estruturas_E_Interface.model;

import Estruturas_E_Interface.service.Fila;
import java.util.ArrayDeque;
import java.util.Queue;

public class FilaArrayDeque<T> implements Fila<T> {
    private Queue<T> fila;

    public FilaArrayDeque() {
        fila = new ArrayDeque<>();
    }

    @Override
    public void enfileirar(T obj) {
        fila.add(obj);
    }

    @Override
    public T desenfileirar() {
        return fila.poll();
    }

    @Override
    public int tamanho() {
        return fila.size();
    }
}
