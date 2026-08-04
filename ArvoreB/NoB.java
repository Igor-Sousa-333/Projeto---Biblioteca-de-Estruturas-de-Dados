package ArvoreB;

public class NoB<T extends Comparable<T>> {
    int t; // Grau mínimo (define o limite de chaves)
    Object[] chaves; // Array para guardar os elementos
    NoB<T>[] filhos; // Array para guardar os ponteiros dos filhos
    int n; // Quantidade atual de chaves no nó
    boolean folha; // Diz se o nó é uma folha (não tem filhos)

    @SuppressWarnings("unchecked")
    public NoB(int t, boolean folha) {
        this.t = t;
        this.folha = folha;
        // Uma árvore B de grau t pode ter no máximo 2*t - 1 chaves
        this.chaves = new Object[2 * t - 1];
        this.filhos = new NoB[2 * t];
        this.n = 0;
    }
}