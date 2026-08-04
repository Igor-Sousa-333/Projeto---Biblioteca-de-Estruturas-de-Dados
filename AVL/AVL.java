package AVL;

import BST.BST;
import BST.BTNode;

// A AVL estende (herda) a BST
public class AVL<T extends Comparable<T>> extends BST<T> {

    public AVL() {
        super(); // Chama o construtor da BST (inicializa raiz e tamanho)
    }

    // --- MÉTODOS AUXILIARES ---

    private int calculateBalance(BTNode<T> node) {
        if (node == null) return 0;
        return alturaDoNo(node.esquerda) - alturaDoNo(node.direita);
    }

    // Método auxiliar para pegar a altura de um nó específico
    private int alturaDoNo(BTNode<T> node) {
        if (node == null){
            return -1;
        }
        return 1 + Math.max(alturaDoNo(node.esquerda), alturaDoNo(node.direita));
    }

    private BTNode<T> rightRotation(BTNode<T> y) {
        BTNode<T> x = y.esquerda;
        BTNode<T> T2 = x.direita;

        x.direita = y;
        y.esquerda = T2;

        return x; // Retorna a nova raiz da subárvore
    }

    private BTNode<T> leftRotation(BTNode<T> x) {
        BTNode<T> y = x.direita;
        BTNode<T> T2 = y.esquerda;

        y.esquerda = x;
        x.direita = T2;

        return y; // Retorna a nova raiz da subárvore
    }

    private BTNode<T> rebalance(BTNode<T> node) {
        int balance = calculateBalance(node);

        // Caso Esquerda-Esquerda
        if (balance > 1 && calculateBalance(node.esquerda) >= 0) {
            return rightRotation(node);
        }
        // Caso Direita-Direita
        if (balance < -1 && calculateBalance(node.direita) <= 0) {
            return leftRotation(node);
        }
        // Caso Esquerda-Direita
        if (balance > 1 && calculateBalance(node.esquerda) < 0) {
            node.esquerda = leftRotation(node.esquerda);
            return rightRotation(node);
        }
        // Caso Direita-Esquerda
        if (balance < -1 && calculateBalance(node.direita) > 0) {
            node.direita = rightRotation(node.direita);
            return leftRotation(node);
        }

        return node; // Retorna o nó inalterado se já estiver balanceado
    }

    private void rebalanceUp(BTNode<T> node) {
    }

    // --- OVERRIDES (SOBRESCREVENDO INSERT E REMOVE) ---

    @Override
    public void insert(T element) {
        raiz = insertAVL(raiz, element);
    }

    private BTNode<T> insertAVL(BTNode<T> node, T element) {
        // 1. Inserção normal da BST
        if (node == null) {
            tamanho++;
            return new BTNode<>(element);
        }

        if (element.compareTo(node.dado) < 0) {
            node.esquerda = insertAVL(node.esquerda, element);
        } else if (element.compareTo(node.dado) > 0) {
            node.direita = insertAVL(node.direita, element);
        } else {
            return node; // Valores duplicados não são permitidos
        }

        // 2. Rebalanceamento dinâmico subindo (rebalanceUp implícito)
        return rebalance(node);
    }

    @Override
    public void remove(T element) {
        int tamanhoAntes = tamanho;
        raiz = removeAVL(raiz, element);

        if (tamanho < tamanhoAntes) {
            System.out.println("Elemento " + element + " removido da AVL com sucesso.");
        } else {
            System.out.println("Elemento " + element + " não encontrado para remoção.");
        }
    }

    private BTNode<T> removeAVL(BTNode<T> node, T element) {
        // 1. Remoção normal da BST
        if (node == null) return null;

        if (element.compareTo(node.dado) < 0) {
            node.esquerda = removeAVL(node.esquerda, element);
        } else if (element.compareTo(node.dado) > 0) {
            node.direita = removeAVL(node.direita, element);
        } else {
            // Achou o nó a ser removido
            tamanho--;

            if (node.esquerda == null) return node.direita;
            if (node.direita == null) return node.esquerda;

            BTNode<T> sucessor = encontrarMenor(node.direita);
            node.dado = sucessor.dado;
            tamanho++; // Ajuste pois a recursão abaixo fará o tamanho diminuir novamente
            node.direita = removeAVL(node.direita, sucessor.dado);
        }

        // 2. Rebalanceamento dinâmico após remoção
        return rebalance(node);
    }

    private BTNode<T> encontrarMenor(BTNode<T> node) {
        while (node.esquerda != null) {
            node = node.esquerda;
        }
        return node;
    }
}