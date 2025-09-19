
package bst;

import static bst.BST.*;
import java.util.Scanner;

/**
 *
 * @author odams
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String args[]) {

        // a árvore está vazia então o objeto raiz tem o valor null
        ARVORE raiz = null;

        int op = 0, achou, numero;

        do {
            op = menu(op);

            switch (op) {

                case 1: // inserir na árvore

                    System.out.println("Digite o número a ser inserido na árvore: ");
                    numero = LER.nextInt();

                    raiz = inserir(raiz, numero);

                    System.out.println("Números inseridos na árvore!!");
                    break;

                case 2: // Percorrer e imprimir usando o método pré-ordem
                    if (raiz == null) {
                        // a árvore está vazia
                        System.out.println("Árvore vazia!!");
                    } else {
                        // a árvore contém elementos e estes serão mostrados em ordem
                        System.out.println("Listando todos os elementos da árvore em pré ordem");
                        imprimirPreOrdem(raiz);
                    }

                    break;

                case 3: // Percorrer e imprimir usando o método pré-ordem
                    if (raiz == null) {
                        // a árvore está vazia
                        System.out.println("Árvore vazia!!");
                    } else {
                        // a árvore contém elementos e estes serão mostrados em ordem
                        System.out.println("Listando todos os elementos da árvore em ordem");
                        imprimirEmOrdem(raiz);
                    }
                    break;

                case 4: // Percorrer e imprimir usando o método pré-ordem
                    if (raiz == null) {
                        // a árvore está vazia
                        System.out.println("Árvore vazia!!");
                    } else {
                        // a árvore contém elementos e estes serão mostrados em ordem
                        System.out.println("Listando todos os elementos da árvore em ordem");
                        imprimirPosOrdem(raiz);
                    }
                    break;

                case 5: // Excluir elemento
                    if (raiz == null) {
                        // a árvore está vazia
                        System.out.println("Árvore vazia!!");
                    } else {
                        System.out.println("Excluir elemento da árvore");
                        
                        // Seu código aqui
                        
                    }
                    break;

                case 6: // Pesquisar um elemento na árvore
                    if (raiz == null) {
                        // a árvore está vazia 
                        System.out.println("Árvore vazia!!");
                    } else {
                        System.out.println("Pesquisar");
                        System.out.println("Digite o número a ser pesquisado:");
                        int num = LER.nextInt();

                        System.out.println("Pesquisando...");

//                        raiz = _______(_________________);

                    }
                    break;

                case 9:
                    if (raiz == null) {
                        System.out.println("Árvore vazia!!");
                    } else {
                        raiz = null;
                        System.out.println("Árvore esvaziada!!");
                    }

                default:
                    System.out.println("Opção inválida!!");
            }
        } while (op != 0);
    }

    public static int menu(int op) {
        System.out.println("\nMENU DE OPÇÕES - ÁRVORE BINÁRIA DE BUSCA\n");
        System.out.println("1 - Inserir elemento");
        System.out.println("2 - Imprimir pré-ordem");
        System.out.println("3 - Imprimir em-ordem");
        System.out.println("4 - Imprimir pós-ordem");
        System.out.println("5 - Excluir elemento");
        System.out.println("6 - Pesquisar elemento");

        System.out.println("9 - Esvaziar a árvore");
        System.out.println("0 - Sair");

        System.out.print("Digite sua opção: ");
        op = LER.nextInt();

        return op;
    }
}
