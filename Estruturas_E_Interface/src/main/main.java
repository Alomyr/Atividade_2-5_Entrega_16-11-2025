package Estruturas_E_Interface;

import Estruturas_E_Interface.model.Cliente;
import Estruturas_E_Interface.model.FilaArrayDeque;
import Estruturas_E_Interface.model.FilaLinkedList;
import Estruturas_E_Interface.service.Fila;

public class main {
    public static void Main(String[] args) {
    // Escolha qual fila usar:
        // Fila<Cliente> fila = new FilaLinkedList<>();
        Fila<Cliente> fila = new FilaArrayDeque<>();

        fila.enfileirar(new Cliente("Ana", "A001"));
        fila.enfileirar(new Cliente("Bruno", "A002"));
        fila.enfileirar(new Cliente("Carla", "A003"));

        System.out.println("Clientes aguardando: " + fila.tamanho());

        Cliente atendido;
        while ((atendido = fila.desenfileirar()) != null) {
            System.out.println("Atendendo -> " + atendido);
            System.out.println("Restam " + fila.tamanho() + " clientes na fila.\n");
        }

        System.out.println("Todos os clientes foram atendidos!");
    }
}