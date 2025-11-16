package Estruturas_E_Interface.service;

public interface Fila<T> {
    void enfileirar(T obj);
    T desenfileirar();
    int tamanho();
}
