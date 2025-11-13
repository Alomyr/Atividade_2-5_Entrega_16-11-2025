//TODO: colocar o projeto como publico
public class main {
    public static void main(String[] args) {
        // Escolha qual fila usar:
        // Fila<Cliente> fila = new FilaLinkedList<>();
        Fila<Cliente> fila = new FilaArrayDeque<>();

        // Inserindo clientes
        fila.enfileirar(new Cliente("Ana", "A001"));
        fila.enfileirar(new Cliente("Bruno", "A002"));
        fila.enfileirar(new Cliente("Carla", "A003"));

        System.out.println("Clientes aguardando: " + fila.tamanho());

        // Atendendo clientes na ordem correta
        Cliente atendido;
        while ((atendido = fila.desenfileirar()) != null) {
            System.out.println("Atendendo -> " + atendido);
            System.out.println("Restam " + fila.tamanho() + " clientes na fila.\n");
        }

        System.out.println("Todos os clientes foram atendidos!");
    }
}