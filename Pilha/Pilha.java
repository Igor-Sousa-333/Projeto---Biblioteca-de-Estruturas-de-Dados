package Pilha;

import java.util.ArrayList;

public class Pilha<T> {
    private ArrayList<T> elementos;
    private int capacidade;

    //
    public void create(int capacidade) {
        this.capacidade = capacidade;
        this.elementos = new ArrayList<>();
    }

    public boolean isEmpty() {
        //pergunta se a pilha está vazia
        return elementos.isEmpty();
    }

    public boolean isFull() {
        // A pilha está cheia se o tamanho atual do ArrayList for igual à capacidade definida
        return elementos.size() == capacidade;
    }

    public void push(T elemento) {
        if (!isFull()) {
            elementos.add(elemento); // O add() sempre insere no final da lista, que funciona como o nosso "topo"
            System.out.println("Elemento " + elemento + " inserido no topo.");
        } else {
            System.out.println("Erro: Não é possível inserir. A Pilha está cheia!");
        }
    }

    public T pop() {
        if (!isEmpty()) {
            // Removemos e retornamos o elemento que está no último índice (topo)
            int indiceTopo = elementos.size() - 1;
            return elementos.remove(indiceTopo); 
        }
        else {
            System.out.println("Erro: Não é possível remover. A Pilha está vazia!");
            return null;
        }
    }

    public T top() {
        if (!isEmpty()) {
            // Apenas pegamos o elemento do último índice sem remover
            int indiceTopo = elementos.size() - 1;
            return elementos.get(indiceTopo);
        }
        else{
        System.out.println("Erro: A Pilha está vazia, não há topo.");
        return null;
        }
    }
}