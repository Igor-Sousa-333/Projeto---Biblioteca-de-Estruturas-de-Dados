package ListaSimples;

public class ListaSimples<T> implements LinkedList<T> {
    private No<T> cabeca; // O primeiro elemento da lista
    private int tamanho;

    public ListaSimples() {
        this.cabeca = null;
        this.tamanho = 0;
    }

    @Override
    public boolean isEmpty() {
        return cabeca == null;
    }

    @Override
    public int size() {
        return tamanho;
    }

    @Override
    public void insert(T element) {
        // Criando o novo nó explicitamente com <T>
        No<T> novoNo = new No<T>(element);

        if (isEmpty()) {
            cabeca = novoNo; // Se a lista estiver vazia, ele vira o primeiro
        } else {
            // Se não estiver, viajamos até o último nó e o conectamos lá
            No<T> atual = cabeca;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novoNo;
        }
        tamanho++;
        System.out.println("Elemento " + element + " inserido na lista.");
    }

    @Override
    public T search(T element) {
        No<T> atual = cabeca;
        while (atual != null) {
            if (atual.dado.equals(element)) {
                return atual.dado; // Encontrou!
            }
            atual = atual.proximo; // Pula pro próximo
        }
            System.out.println("Elemento " + element + " não encontrado.");
            return null;
    }

    @Override
    public void remove(T element) {
        if (isEmpty()) return;

        // Se for o primeiro elemento, apenas mudamos a cabeça para o próximo
        if (cabeca.dado.equals(element)) {
            cabeca = cabeca.proximo;
            tamanho--;
            System.out.println("Elemento " + element + " removido.");
            return;
        }

        No<T> atual = cabeca;
        // Percorre até achar o elemento que está DEPOIS do atual
        while (atual.proximo != null && !atual.proximo.dado.equals(element)) {
            atual = atual.proximo;
        }

        // Se achou, faz a seta pular o elemento, removendo-o da corrente
        if (atual.proximo != null) {
            atual.proximo = atual.proximo.proximo;
            tamanho--;
            System.out.println("Elemento " + element + " removido.");
        } else {
            System.out.println("Erro: Elemento " + element + " não existe para ser removido.");
        }
    }

    @Override
    @SuppressWarnings("unchecked") //suprime o aviso de conversão não verificada onde convertemos
    public T[] toArray() {
        T[] array = (T[]) new Object[tamanho];
        No<T> atual = cabeca;
        int i = 0;

        while (atual != null) {
            array[i] = atual.dado;
            atual = atual.proximo;
            i++;
        }
        return array;
    }
}