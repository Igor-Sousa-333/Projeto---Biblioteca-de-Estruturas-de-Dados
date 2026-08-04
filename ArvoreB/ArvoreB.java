package ArvoreB;

public class ArvoreB<T extends Comparable<T>> {
    private NoB<T> raiz;
    private int t; // Grau mínimo da árvore

    public ArvoreB(int t) {
        this.raiz = null;
        this.t = t;
    }

    // --- BUSCA ---
    public boolean search(T element) {
        if (raiz == null) {
            System.out.println("A árvore B está vazia.");
            return false;
        }
        boolean achou = buscarNo(raiz, element) != null;
        if (achou) {
            System.out.println("Elemento " + element + " encontrado na Árvore B!");
        } else {
            System.out.println("Elemento " + element + " não existe na Árvore B.");
        }
        return achou;
    }

    @SuppressWarnings("unchecked")
    private NoB<T> buscarNo(NoB<T> no, T element) {
        int i = 0;
        while (i < no.n && element.compareTo((T) no.chaves[i]) > 0) {
            i++;
        }
        if (i < no.n && element.compareTo((T) no.chaves[i]) == 0) {
            return no;
        }
        if (no.folha) {
            return null;
        }
        return buscarNo(no.filhos[i], element);
    }

    // --- INSERÇÃO ---
    public void insert(T element) {
        if (raiz == null) {
            raiz = new NoB<T>(t, true);
            raiz.chaves[0] = element;
            raiz.n = 1;
            System.out.println("Elemento " + element + " inserido como raiz.");
            return;
        }

        if (raiz.n == 2 * t - 1) {
            // Se a raiz encheu, a árvore cresce para cima
            NoB<T> novaRaiz = new NoB<T>(t, false);
            novaRaiz.filhos[0] = raiz;
            dividirFilho(novaRaiz, 0, raiz);
            inserirNaoCheio(novaRaiz, element);
            raiz = novaRaiz;
        } else {
            inserirNaoCheio(raiz, element);
        }
        System.out.println("Elemento " + element + " inserido na Árvore B.");
    }

    @SuppressWarnings("unchecked")
    private void inserirNaoCheio(NoB<T> no, T element) {
        int i = no.n - 1;
        if (no.folha) {
            while (i >= 0 && element.compareTo((T) no.chaves[i]) < 0) {
                no.chaves[i + 1] = no.chaves[i];
                i--;
            }
            no.chaves[i + 1] = element;
            no.n = no.n + 1;
        } else {
            while (i >= 0 && element.compareTo((T) no.chaves[i]) < 0) {
                i--;
            }
            i++;
            if (no.filhos[i].n == 2 * t - 1) {
                dividirFilho(no, i, no.filhos[i]);
                if (element.compareTo((T) no.chaves[i]) > 0) {
                    i++;
                }
            }
            inserirNaoCheio(no.filhos[i], element);
        }
    }

    @SuppressWarnings("unchecked")
    private void dividirFilho(NoB<T> pai, int i, NoB<T> filho) {
        NoB<T> novoNo = new NoB<T>(filho.t, filho.folha);
        novoNo.n = t - 1;

        for (int j = 0; j < t - 1; j++) {
            novoNo.chaves[j] = filho.chaves[j + t];
        }
        if (!filho.folha) {
            for (int j = 0; j < t; j++) {
                novoNo.filhos[j] = filho.filhos[j + t];
            }
        }
        filho.n = t - 1;

        for (int j = pai.n; j >= i + 1; j--) {
            pai.filhos[j + 1] = pai.filhos[j];
        }
        pai.filhos[i + 1] = novoNo;

        for (int j = pai.n - 1; j >= i; j--) {
            pai.chaves[j + 1] = pai.chaves[j];
        }
        pai.chaves[i] = filho.chaves[t - 1];
        pai.n = pai.n + 1;
    }

    // --- IMPRESSÃO ---
    public void print() {
        System.out.print("Árvore B: [ ");
        imprimirNo(raiz);
        System.out.println("]");
    }

    private void imprimirNo(NoB<T> no) {
        if (no != null) {
            int i;
            for (i = 0; i < no.n; i++) {
                if (!no.folha) {
                    imprimirNo(no.filhos[i]);
                }
                System.out.print(no.chaves[i] + " ");
            }
            if (!no.folha) {
                imprimirNo(no.filhos[i]);
            }
        }
    }
}