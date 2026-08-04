package Fila;

import java.util.ArrayList;

public class Fila<T> {
    private ArrayList<T> elementos;
    private int capacidade;

    // Inicializa a Fila com uma capacidade máxima definida
    public void create(int capacidade) {
        this.capacidade = capacidade;
        this.elementos = new ArrayList<>();
    }

    public boolean isEmpty() {
        return elementos.isEmpty();
    }

    public boolean isFull() {
        return elementos.size() == capacidade;
    }

    // Enqueue: Adiciona um elemento no final da fila
    public void enqueue(T elemento) {
        if (!isFull()) {
            elementos.add(elemento); // O add do ArrayList sempre joga pro final, igual quem chega numa fila
            System.out.println("Elemento " + elemento + " entrou na fila.");
        } else {
            System.out.println("Erro: Não é possível entrar. A Fila está cheia!");
        }
    }

    // Dequeue: Remove e retorna o primeiro elemento da fila
    public T dequeue() {
        if (!isEmpty()) {
            // O remove(0) tira o primeiro elemento e já "puxa" os outros para frente automaticamente!
            return elementos.remove(0);
        }
        System.out.println("Erro: Não é possível remover. A Fila está vazia!");
        return null;
    }

    // Head: Apenas espia quem é o primeiro da fila, sem remover
    public T head() {
        if (!isEmpty()) {
            return elementos.get(0);
        }
        System.out.println("Erro: A Fila está vazia, não há primeiro elemento (head).");
        return null;
    }
}