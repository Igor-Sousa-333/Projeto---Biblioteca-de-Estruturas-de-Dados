package ListaDupla;

public class NoDuplo<T> {
    T dado;
    NoDuplo<T> proximo;
    NoDuplo<T> anterior; // A grande novidade da lista dupla!

    public NoDuplo(T dado) {
        this.dado = dado;
        this.proximo = null;
        this.anterior = null;
    }
}