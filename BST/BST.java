package BST;

public class BST<T extends Comparable<T>> implements BT<T> {
    protected BTNode<T> raiz;
    protected int tamanho;

    public BST() {
        this.raiz = null;
        this.tamanho = 0;
    }

    @Override
    public BTNode<T> getRoot() {
        return raiz;
    }

    @Override
    public boolean isEmpty() {
        return raiz == null;
    }

    @Override
    public int size() {
        return tamanho;
    }

    // --- ALTURA ---
    @Override
    public int height() {
        return calcularAltura(raiz);
    }

    private int calcularAltura(BTNode<T> no) {
        if (no == null) {
            return -1; // Por convenção, a altura de uma árvore vazia é -1
        }
        return 1 + Math.max(calcularAltura(no.esquerda), calcularAltura(no.direita));
    }

    // --- INSERÇÃO ---
    @Override
    public void insert(T value) {
        raiz = inserirRecursivo(raiz, value);
    }

    private BTNode<T> inserirRecursivo(BTNode<T> atual, T value) {
        if (atual == null) {
            tamanho++;
            return new BTNode<>(value);
        }
        if (value.compareTo(atual.dado) < 0) {
            atual.esquerda = inserirRecursivo(atual.esquerda, value);
        } else if (value.compareTo(atual.dado) > 0) {
            atual.direita = inserirRecursivo(atual.direita, value);
        }
        return atual; // Se for igual, não insere duplicado
    }

    // --- BUSCA ---
    @Override
    public BTNode<T> search(T elem) {
        return buscarRecursivo(raiz, elem);
    }

    private BTNode<T> buscarRecursivo(BTNode<T> atual, T elem) {
        if (atual == null || atual.dado.equals(elem)) {
            return atual;
        }
        if (elem.compareTo(atual.dado) < 0) {
            return buscarRecursivo(atual.esquerda, elem);
        }
        return buscarRecursivo(atual.direita, elem);
    }

    // --- REMOÇÃO ---
    @Override
    public void remove(T key) {
        int tamanhoAntes = tamanho;
        raiz = removerRecursivo(raiz, key);
        if (tamanho < tamanhoAntes) {
            System.out.println("Elemento " + key + " removido com sucesso.");
        } else {
            System.out.println("Elemento " + key + " não encontrado para remoção.");
        }
    }

    private BTNode<T> removerRecursivo(BTNode<T> atual, T key) {
        if (atual == null) return null;

        if (key.compareTo(atual.dado) < 0) {
            atual.esquerda = removerRecursivo(atual.esquerda, key);
        } else if (key.compareTo(atual.dado) > 0) {
            atual.direita = removerRecursivo(atual.direita, key);
        } else {
            // Achou o nó! Vamos remover.
            tamanho--;

            // Caso 1 e 2: Sem filhos ou apenas 1 filho
            if (atual.esquerda == null) return atual.direita;
            if (atual.direita == null) return atual.esquerda;

            // Caso 3: Tem 2 filhos. Pegamos o menor dos maiores (sucessor)
            tamanho++; // Compensamos a subtração, pois a chamada recursiva abaixo vai subtrair de novo
            BTNode<T> sucessor = encontrarMenor(atual.direita);
            atual.dado = sucessor.dado;
            atual.direita = removerRecursivo(atual.direita, sucessor.dado);
        }
        return atual;
    }

    private BTNode<T> encontrarMenor(BTNode<T> no) {
        while (no.esquerda != null) {
            no = no.esquerda;
        }
        return no;
    }

    // --- RETORNANDO ARRAYS (TRAVESSIAS) ---

    @SuppressWarnings("unchecked")
    private T[] criarArray() {
        return (T[]) new Comparable[tamanho];
    }

    @Override
    public T[] preOrder() {
        T[] array = criarArray();
        preOrderRec(raiz, array, new int[]{0}); // Usamos um array de int para passar a referência do índice
        return array;
    }
    private void preOrderRec(BTNode<T> no, T[] array, int[] idx) {
        if (no != null) {
            array[idx[0]++] = no.dado;
            preOrderRec(no.esquerda, array, idx);
            preOrderRec(no.direita, array, idx);
        }
    }

    @Override
    public T[] order() {
        T[] array = criarArray();
        orderRec(raiz, array, new int[]{0});
        return array;
    }
    private void orderRec(BTNode<T> no, T[] array, int[] idx) {
        if (no != null) {
            orderRec(no.esquerda, array, idx);
            array[idx[0]++] = no.dado;
            orderRec(no.direita, array, idx);
        }
    }

    @Override
    public T[] postOrder() {
        T[] array = criarArray();
        postOrderRec(raiz, array, new int[]{0});
        return array;
    }
    private void postOrderRec(BTNode<T> no, T[] array, int[] idx) {
        if (no != null) {
            postOrderRec(no.esquerda, array, idx);
            postOrderRec(no.direita, array, idx);
            array[idx[0]++] = no.dado;
        }
    }
}