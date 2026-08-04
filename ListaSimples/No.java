package ListaSimples;

public class No<T> {
    T dado;
    No<T> proximo;

    public No(T dado) {
        this.dado = dado;
        this.proximo = null; // Quando o nó é criado, ele não aponta para ninguém inicialmente
    }
}