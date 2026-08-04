package BST;

public class BTNode<T> {
    public T dado;
    public BTNode<T> esquerda;
    public BTNode<T> direita;

    public BTNode(T dado) {
        this.dado = dado;
        this.esquerda = null;
        this.direita = null;
    }
}