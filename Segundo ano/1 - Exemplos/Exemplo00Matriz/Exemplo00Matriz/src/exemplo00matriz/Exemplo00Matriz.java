/*
 * Exemplo 01: 
    Declaração e acesso a matriz; 
    Ler/preencher uma matriz; 
    Imprimir/visualizar uma matriz; e,
    Somar todos os elementos.
 */
package exemplo00matriz;

import java.util.Scanner;

/**
 *
 * @author odams
 */
public class Exemplo00Matriz {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {

        int m = 0;
        int n = 0;
        int soma = 0;

        m = ler(m);
        n = ler(n);

        int mat[][] = new int[m][n];

        mat = lerMatriz(mat, m, n);

        soma = somarElementosMatriz(mat, m, n);

        imprimirMatriz(mat, m, n);

        imprimirSomarMatriz(soma);

    }

    public static int ler(int aux) {
        aux = LER.nextInt();
        return aux;
    }

    public static int[][] lerMatriz(int mat[][], int m, int n) {
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = LER.nextInt();
            }

        }
        return mat;
    }

    public static void imprimirMatriz(int mat[][], int m, int n) {
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(" M[" + i + "][" + j + "]=" + mat[i][j]);
            }
            System.out.println();
        }

    }

    public static int somarElementosMatriz(int mat[][], int m, int n) {
        int soma = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                soma += mat[i][j];

            }
        }
        return soma;
    }

    public static void imprimirSomarMatriz(int soma) {
        System.out.println("soma: " + soma);
    }
}
