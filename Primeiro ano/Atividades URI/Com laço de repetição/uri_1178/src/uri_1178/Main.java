package uri_1178;

import java.util.Scanner;

/**
 *
 * @author ALANA
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        double n = 0;
        double vetor[] = new double[100];
        n = lerN(n);
        vetor = preencherVetor(n, vetor);
        imprimir(vetor);
    }

    public static double lerN(double n) {
        n = LER.nextDouble();
        return n;
    }

    public static double[] preencherVetor(double n, double vetor[]) {
        vetor[0] = n;
        for (int i = 1, i2 = 0; i < vetor.length; i++, i2++) {
            vetor[i] = vetor[i2] / 2.00;
        }
        return vetor;
    }

    public static void imprimir(double vetor[]) {
        for (int i = 0; i < vetor.length; i++) {
            System.out.format("N[" + i + "] = %.4f\n", vetor[i]);
        }
    }
}
