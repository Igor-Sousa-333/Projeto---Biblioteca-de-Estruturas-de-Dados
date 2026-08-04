import java.util.Scanner;

import AVL.AVL;
import Fila.Fila;
import Pilha.Pilha;
import ListaSimples.ListaSimples;
import ListaDupla.ListaDupla;
import BST.BST;
import ArvoreB.ArvoreB;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=====================================");
            System.out.println(" Biblioteca de Estruturas de Dados");
            System.out.println("=====================================");
            System.out.println("1 - Pilha");
            System.out.println("2 - Fila");
            System.out.println("3 - Lista Simples");
            System.out.println("4 - Lista Dupla");
            System.out.println("5 - BST");
            System.out.println("6 - AVL");
            System.out.println("7 - Arvore B");
            System.out.println("0 - Encerrar");
            System.out.println("=====================================");
            System.out.print("Escolha a estrutura que deseja testar: ");

            opcao = leitor.nextInt();

            switch (opcao) {
                case 1:
                    menuPilha(leitor); // Chamando o submenu da Pilha!
                    break;
                case 2:
                    menuFila(leitor); // Substituímos o aviso de "em construção"
                    break;
                case 3:
                    menuListaSimples(leitor);
                    break;
                case 4:
                    menuListaDupla(leitor);
                    break;
                case 5:
                    menuBST(leitor);
                    break;
                case 7:
                    menuArvoreB(leitor);
                case 0:
                    System.out.println("\nEncerrando o sistema. Até logo!");
                    break;
                default:
                    System.out.println("\nOpção inválida! Escolha um número do menu.\n");
            }
        }
        leitor.close();
    }

    // --- SUBMENUS ---


    private static void menuPilha(Scanner leitor2) {
        Pilha<Integer> pilha = new Pilha<Integer>();

        System.out.print("\nDigite a capacidade máxima da Pilha: ");
        int capacidade = leitor2.nextInt();
        pilha.create(capacidade); // Inicializando a pilha

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- SUBMENU: PILHA ---");
            System.out.println("1 - Push (Inserir)");
            System.out.println("2 - Pop (Remover)");
            System.out.println("3 - Top (Ver topo)");
            System.out.println("4 - Verificar se está vazia (isEmpty)");
            System.out.println("5 - Verificar se está cheia (isFull)");
            System.out.println("0 - Voltar ao Menu Principal");
            System.out.print("Escolha uma operação: ");

            opcao = leitor2.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o número para inserir (Push): ");
                    int valor = leitor2.nextInt();
                    pilha.push(valor);
                    break;
                case 2:
                    Integer removido = pilha.pop();
                    if (removido != null) {
                        System.out.println("Elemento " + removido + " foi removido da pilha.");
                    }
                    break;
                case 3:
                    Integer topo = pilha.top();
                    if (topo != null) {
                        System.out.println("O elemento no topo é: " + topo);
                    }
                    break;
                case 4:
                    System.out.println("A pilha está vazia? " + (pilha.isEmpty() ? "Sim" : "Não"));
                    break;
                case 5:
                    System.out.println("A pilha está cheia? " + (pilha.isFull() ? "Sim" : "Não"));
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    private static void menuFila(Scanner leitor3) {
        Fila<Integer> fila = new Fila<Integer>();

        System.out.print("\nDigite a capacidade máxima da Fila: ");
        int capacidade = leitor3.nextInt();
        fila.create(capacidade);

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- SUBMENU: FILA ---");
            System.out.println("1 - Enqueue (Entrar na fila)");
            System.out.println("2 - Dequeue (Sair da fila)");
            System.out.println("3 - Head (Ver primeiro da fila)");
            System.out.println("4 - Verificar se está vazia (isEmpty)");
            System.out.println("5 - Verificar se está cheia (isFull)");
            System.out.println("0 - Voltar ao Menu Principal");
            System.out.print("Escolha uma operação: ");

            opcao = leitor3.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o número para inserir (Enqueue): ");
                    int valor = leitor3.nextInt();
                    fila.enqueue(valor);
                    break;
                case 2:
                    Integer removido = fila.dequeue();
                    if (removido != null) {
                        System.out.println("Elemento " + removido + " saiu da fila.");
                    }
                    break;
                case 3:
                    Integer primeiro = fila.head();
                    if (primeiro != null) {
                        System.out.println("O primeiro elemento da fila (head) é: " + primeiro);
                    }
                    break;
                case 4:
                    System.out.println("A fila está vazia? " + (fila.isEmpty() ? "Sim" : "Não"));
                    break;
                case 5:
                    System.out.println("A fila está cheia? " + (fila.isFull() ? "Sim" : "Não"));
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    private static void menuListaSimples(Scanner leitor4) {
        // Usamos <Integer> explicitamente para evitar aquele mesmo erro de tipagem!
        ListaSimples<Integer> lista = new ListaSimples<Integer>();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- SUBMENU: LISTA SIMPLES ---");
            System.out.println("1 - Insert (Inserir elemento)");
            System.out.println("2 - Remove (Remover elemento)");
            System.out.println("3 - Search (Buscar elemento)");
            System.out.println("4 - Size (Verificar tamanho)");
            System.out.println("5 - isEmpty (Verificar se está vazia)");
            System.out.println("6 - toArray (Imprimir lista)");
            System.out.println("0 - Voltar ao Menu Principal");
            System.out.print("Escolha uma operação: ");

            opcao = leitor4.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o número para inserir: ");
                    int valor = leitor4.nextInt();
                    lista.insert(valor);
                    break;
                case 2:
                    System.out.print("Digite o número para remover: ");
                    int valorRemover = leitor4.nextInt();
                    lista.remove(valorRemover);
                    break;
                case 3:
                    System.out.print("Digite o número para buscar: ");
                    int valorBuscar = leitor4.nextInt();
                    Integer encontrado = lista.search(valorBuscar);
                    if (encontrado != null) {
                        System.out.println("Elemento " + encontrado + " encontrado na lista!");
                    }
                    break;
                case 4:
                    System.out.println("Tamanho da lista: " + lista.size());
                    break;
                case 5:
                    System.out.println("A lista está vazia? " + (lista.isEmpty() ? "Sim" : "Não"));
                    break;
                case 6:
                    // Pegamos o array gerado e iteramos para imprimir de forma legível
                    Object[] array = lista.toArray();
                    System.out.print("Elementos da lista: [ ");
                    for (Object num : array) {
                        System.out.print(num + " ");
                    }
                    System.out.println("]");
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    private static void menuListaDupla(Scanner leitor4) {
        ListaDupla<Integer> lista = new ListaDupla<Integer>();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- SUBMENU: LISTA DUPLAMENTE ENCADEADA ---");
            System.out.println("1 - Insert (Inserir no final)");
            System.out.println("2 - InsertFirst (Inserir no início)");
            System.out.println("3 - Remove (Remover valor específico)");
            System.out.println("4 - RemoveFirst (Remover do início)");
            System.out.println("5 - RemoveLast (Remover do final)");
            System.out.println("6 - Search (Buscar elemento)");
            System.out.println("7 - Print (Imprimir usando toArray)");
            System.out.println("8 - Size (Ver tamanho da lista)");
            System.out.println("9 - isEmpty (Verificar se está vazia)");
            System.out.println("0 - Voltar ao Menu Principal");
            System.out.print("Escolha uma operação: ");

            opcao = leitor4.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o número para inserir no final: ");
                    lista.insert(leitor4.nextInt());
                    System.out.println("Inserido com sucesso!");
                    break;
                case 2:
                    System.out.print("Digite o número para inserir no início: ");
                    lista.insertFirst(leitor4.nextInt());
                    System.out.println("Inserido no início com sucesso!");
                    break;
                case 3:
                    System.out.print("Digite o número para remover: ");
                    lista.remove(leitor4.nextInt());
                    break;
                case 4:
                    lista.removeFirst();
                    System.out.println("Primeiro elemento removido (se existia).");
                    break;
                case 5:
                    lista.removeLast();
                    System.out.println("Último elemento removido (se existia).");
                    break;
                case 6:
                    System.out.print("Digite o número para buscar: ");
                    int valorBuscar = leitor4.nextInt();
                    Integer resultado = lista.search(valorBuscar);
                    if (resultado != null) {
                        System.out.println("Elemento " + resultado + " encontrado na lista!");
                    } else {
                        System.out.println("Elemento não existe na lista.");
                    }
                    break;
                case 7:
                    System.out.print("Elementos (toArray): [ ");
                    // Pega o array e imprime cada item
                    Object[] array = lista.toArray();
                    for (Object item : array) {
                        System.out.print(item + " ");
                    }
                    System.out.println("]");
                    break;
                case 8:
                    System.out.println("Tamanho atual da lista: " + lista.size());
                    break;
                case 9:
                    System.out.println("A lista está vazia? " + (lista.isEmpty() ? "Sim" : "Não"));
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    private static void menuBST(Scanner leitor6) {
        BST<Integer> arvore = new BST<Integer>();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- SUBMENU: ÁRVORE BINÁRIA DE BUSCA (BST) ---");
            System.out.println("1 - Insert (Inserir elemento)");
            System.out.println("2 - Remove (Remover elemento)");
            System.out.println("3 - Search (Buscar elemento)");
            System.out.println("4 - Order (Imprimir em Ordem)");
            System.out.println("5 - Pre-Order (Imprimir em Pré-ordem)");
            System.out.println("6 - Post-Order (Imprimir em Pós-ordem)");
            System.out.println("7 - Height (Ver altura da árvore)");
            System.out.println("8 - Size (Ver quantidade de nós)");
            System.out.println("9 - isEmpty (Verificar se está vazia)");
            System.out.println("0 - Voltar ao Menu Principal");
            System.out.print("Escolha uma operação: ");

            opcao = leitor6.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o número para inserir: ");
                    int valor = leitor6.nextInt();
                    arvore.insert(valor);
                    System.out.println("Elemento " + valor + " inserido com sucesso!");
                    break;
                case 2:
                    System.out.print("Digite o número para remover: ");
                    int valorRemover = leitor6.nextInt();
                    arvore.remove(valorRemover);
                    break;
                case 3:
                    System.out.print("Digite o número para buscar: ");
                    int valorBuscar = leitor6.nextInt();
                    if (arvore.search(valorBuscar) != null) {
                        System.out.println("Elemento " + valorBuscar + " encontrado na árvore!");
                    } else {
                        System.out.println("Elemento " + valorBuscar + " não existe na árvore.");
                    }
                    break;
                case 4:
                    System.out.print("Elementos (Order): [ ");
                    for (Integer n : arvore.order()) System.out.print(n + " ");
                    System.out.println("]");
                    break;
                case 5:
                    System.out.print("Elementos (Pre-Order): [ ");
                    for (Integer n : arvore.preOrder()) System.out.print(n + " ");
                    System.out.println("]");
                    break;
                case 6:
                    System.out.print("Elementos (Post-Order): [ ");
                    for (Integer n : arvore.postOrder()) System.out.print(n + " ");
                    System.out.println("]");
                    break;
                case 7:
                    System.out.println("Altura atual da árvore: " + arvore.height());
                    break;
                case 8:
                    System.out.println("Quantidade total de elementos (Size): " + arvore.size());
                    break;
                case 9:
                    System.out.println("A árvore está vazia? " + (arvore.isEmpty() ? "Sim" : "Não"));
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    private static void menuAVL(Scanner leitor) {
        // Instancia a Árvore AVL
        AVL<Integer> arvore = new AVL<Integer>();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- SUBMENU: ÁRVORE AVL ---");
            System.out.println("1 - Insert (Inserir elemento)");
            System.out.println("2 - Remove (Remover elemento)");
            System.out.println("3 - Search (Buscar elemento)");
            System.out.println("4 - Order (Imprimir em Ordem)");
            System.out.println("5 - Pre-Order (Imprimir em Pré-ordem)");
            System.out.println("6 - Post-Order (Imprimir em Pós-ordem)");
            System.out.println("7 - Height (Ver altura da árvore)");
            System.out.println("8 - Size (Ver quantidade de nós)");
            System.out.println("9 - isEmpty (Verificar se está vazia)");
            System.out.println("0 - Voltar ao Menu Principal");
            System.out.print("Escolha uma operação: ");

            opcao = leitor.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o número para inserir: ");
                    int valor = leitor.nextInt();
                    arvore.insert(valor);
                    System.out.println("Elemento " + valor + " inserido na AVL (com rebalanceamento automático)!");
                    break;
                case 2:
                    System.out.print("Digite o número para remover: ");
                    int valorRemover = leitor.nextInt();
                    arvore.remove(valorRemover);
                    break;
                case 3:
                    System.out.print("Digite o número para buscar: ");
                    int valorBuscar = leitor.nextInt();
                    if (arvore.search(valorBuscar) != null) {
                        System.out.println("Elemento " + valorBuscar + " encontrado na AVL!");
                    } else {
                        System.out.println("Elemento " + valorBuscar + " não existe na AVL.");
                    }
                    break;
                case 4:
                    System.out.print("Elementos (Order): [ ");
                    for (Integer n : arvore.order()) System.out.print(n + " ");
                    System.out.println("]");
                    break;
                case 5:
                    System.out.print("Elementos (Pre-Order): [ ");
                    for (Integer n : arvore.preOrder()) System.out.print(n + " ");
                    System.out.println("]");
                    break;
                case 6:
                    System.out.print("Elementos (Post-Order): [ ");
                    for (Integer n : arvore.postOrder()) System.out.print(n + " ");
                    System.out.println("]");
                    break;
                case 7:
                    System.out.println("Altura atual da AVL: " + arvore.height());
                    break;
                case 8:
                    System.out.println("Quantidade total de elementos (Size): " + arvore.size());
                    break;
                case 9:
                    System.out.println("A AVL está vazia? " + (arvore.isEmpty() ? "Sim" : "Não"));
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    private static void menuArvoreB(Scanner leitor7) {
        // Inicializa uma Árvore B de grau 2 (no máximo 3 chaves por nó)
        ArvoreB<Integer> arvoreB = new ArvoreB<Integer>(2);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- SUBMENU: ÁRVORE B ---");
            System.out.println("1 - Insert (Inserir elemento)");
            System.out.println("2 - Search (Buscar elemento)");
            System.out.println("3 - Print (Imprimir elementos em ordem)");
            System.out.println("0 - Voltar ao Menu Principal");
            System.out.print("Escolha uma operação: ");

            opcao = leitor7.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o número para inserir: ");
                    int valor = leitor7.nextInt();
                    arvoreB.insert(valor);
                    break;
                case 2:
                    System.out.print("Digite o número para buscar: ");
                    int valorBuscar = leitor7.nextInt();
                    arvoreB.search(valorBuscar);
                    break;
                case 3:
                    arvoreB.print();
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}































































