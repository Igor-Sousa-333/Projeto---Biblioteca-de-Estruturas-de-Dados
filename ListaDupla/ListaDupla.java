package ListaDupla;

public class ListaDupla<T> implements DoubleLinkedList<T> {
    private NoDuplo<T> cabeca;
    private NoDuplo<T> cauda;
    private int tamanho;

    public ListaDupla() {
        this.cabeca = null;
        this.cauda = null;
        this.tamanho = 0;
    }

    @Override
    public boolean isEmpty() {
        return tamanho == 0;
    }

    @Override
    public int size() {
        return tamanho;
    }

    // Retorna o próprio elemento se achar, ou null se não achar
    @Override
    public T search(T element) {
        NoDuplo<T> atual = cabeca;
        while (atual != null) {
            if (atual.dado.equals(element)) {
                return atual.dado; // Achou!
            }
            atual = atual.proximo;
        }
        return null; // Não achou
    }

    // Inserção padrão (sempre no final da lista)
    @Override
    public void insert(T element) {
        NoDuplo<T> novoNo = new NoDuplo<>(element);
        if (isEmpty()) {
            cabeca = novoNo;
            cauda = novoNo;
        } else {
            cauda.proximo = novoNo;
            novoNo.anterior = cauda;
            cauda = novoNo;
        }
        tamanho++;
    }

    // Remoção buscando pelo elemento específico
    @Override
    public void remove(T element) {
        NoDuplo<T> atual = cabeca;

        while (atual != null) {
            if (atual.dado.equals(element)) {
                if (atual == cabeca) {
                    removeFirst(); // Se for o primeiro, usa o método já pronto
                } else if (atual == cauda) {
                    removeLast();  // Se for o último, usa o método já pronto
                } else {
                    // Se for no meio, costura os vizinhos
                    atual.anterior.proximo = atual.proximo;
                    atual.proximo.anterior = atual.anterior;
                    tamanho--;
                }
                System.out.println("Elemento " + element + " removido.");
                return; // Encerra após remover o primeiro que achar
            }
            atual = atual.proximo;
        }
        System.out.println("Elemento não encontrado para remoção.");
    }

    // Transforma a lista em um Array padrão do Java
    @SuppressWarnings("unchecked")
    @Override
    public T[] toArray() {
        T[] array = (T[]) new Object[tamanho];
        NoDuplo<T> atual = cabeca;
        int i = 0;

        while (atual != null) {
            array[i++] = atual.dado;
            atual = atual.proximo;
        }
        return array;
    }

    // Insere um elemento bem no início da lista (nova cabeça)
    @Override
    public void insertFirst(T element) {
        NoDuplo<T> novoNo = new NoDuplo<>(element);
        if (isEmpty()) {
            cabeca = novoNo;
            cauda = novoNo;
        } else {
            novoNo.proximo = cabeca;
            cabeca.anterior = novoNo;
            cabeca = novoNo;
        }
        tamanho++;
    }

    // Remove apenas o primeiro elemento (cabeça)
    @Override
    public void removeFirst() {
        if (isEmpty()) return;

        if (cabeca == cauda) { // Só existe um elemento na lista
            cabeca = null;
            cauda = null;
        } else {
            cabeca = cabeca.proximo; // A cabeça passa para o segundo vagão
            cabeca.anterior = null;  // Corta a corda para o vagão antigo
        }
        tamanho--;
    }

    // Remove apenas o último elemento (cauda)
    @Override
    public void removeLast() {
        if (isEmpty()) return;

        if (cabeca == cauda) { // Só existe um elemento
            cabeca = null;
            cauda = null;
        } else {
            cauda = cauda.anterior; // A cauda volta uma posição
            cauda.proximo = null;   // Corta a corda para frente
        }
        tamanho--;
    }
}