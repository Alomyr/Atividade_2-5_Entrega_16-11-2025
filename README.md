# Atividade_2-5_Entrega_16-11-2025

## struturas e Interfaces (2 pts)

Entrega: 16/11/2025

### Aulas relacionadas:
23/09 – Interfaces, múltipla implementação e modularização

30/10 – Aplicações POO em listas e pilhas

04/11 – Aplicações POO em árvores e grafos

06/11 – Integração com algoritmos (ligação com EDB2)

Você deverá criar a interface genérica Fila<T> que represente uma fila (estrutura de dados FIFO – First In, First Out).

## Requisitos:
A interface deve conter os métodos:
	void enfileirar(T obj)
	
	T desenfileirar()
	
	int tamanho()

### Implementar duas versões concretas:
	FilaLinkedList<T> usando LinkedList<T>
	FilaArrayDeque<T> usando ArrayDeque<T>
### Criar uma classe Cliente (com atributos nome e senha) e simular um sistema de fila de atendimento:
	Inserir clientes na fila.
	Atender clientes na ordem correta.
	Mostrar a quantidade de clientes aguardando.

## Critérios de Avaliação (2 pts)
0,5 pt → Definiu corretamente a interface Fila<T>.

0,5 pt → Implementação funcional com LinkedList.

0,5 pt → Implementação funcional com ArrayDeque.

0,5 pt → Demonstração da simulação de atendimento no Main.

# 📂 Estrutura do Projeto
		Estruturas_E_Interface/
		├── src/
		│   └── main/
		│        ├── Estruturas_E_Interface/
		│        │     └── main.java
		│        ├── model/
		│        │     ├── Cliente.java
		│        │     ├── FilaArrayDeque.java
		│        │     └── FilaLinkedList.java
		│        └── service/
		│              └── Fila.java
		└── README.md

# ▶️ Exemplo de Execução
		Clientes aguardando: 3
		Atendendo -> Cliente: Ana (Senha: A001)
		Restam 2 clientes na fila.

		Atendendo -> Cliente: Bruno (Senha: A002)
		Restam 1 clientes na fila.

		Atendendo -> Cliente: Carla (Senha: A003)
		Restam 0 clientes na fila.

		Todos os clientes foram atendidos!
