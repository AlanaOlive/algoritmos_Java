package uri_1743;

import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        int vetor1[] = new int[5];
        int vetor2[] = new int[5];
        int a = 1;
        vetor1 = preencherVetores(vetor1);
        vetor2 = preencherVetores(vetor2);
        verificarCompat(vetor1, vetor2);

    }

    public static int lerValores(int val) {
        do {
            val = LER.nextInt();
        } while (val < 0 || val > 1);
        return val;
    }

    public static int[] preencherVetores(int vetor[]) {
        for (int i = 0; i < vetor.length; i++) {
            int aux = 0;
            aux = lerValores(aux);
            vetor[i] = aux;
        }
        return vetor;
    }

    public static void verificarCompat(int vetor1[], int vetor2[]) {
        char aux = ' ';
        for (int i = 0; i < vetor1.length; i++) {
            if (vetor1[i] != vetor2[i]) {
                aux = 'Y';
            } else {
                aux = 'N';
            }
        }
        imprimir(aux);
    }

    public static void imprimir(char aux) {
        System.out.println(aux);
    }
}
