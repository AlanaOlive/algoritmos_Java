package uri_1099;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        int x = 0;
        x = lerX(x);
        verificarImpar(x);
    }

    public static int lerX(int x) {
        do {
            x = LER.nextInt();
        } while (x <= 0);
        return x;
    }

    public static int lerValores(int val) {
        val = LER.nextInt();
        return val;
    }

    public static void verificarImpar(int x) {

        int i = 0;
        int i2 = 0;
        int cont = 0;

        do {
            int soma = 0;
            i = lerValores(i);
            i2 = lerValores(i2);
            if (i < i2) {
                while (i < i2) {
                    i++;
                    if (i % 2 != 0) {
                        soma += i;
                    }
                }
                imprimir(soma);
            }
            if (i > i2) {
                while (i > i2) {
                    i--;
                    if (i % 2 != 0) {
                        soma += i;
                    }

                }
                imprimir(soma);
            }
            if (i == i2) {
                soma = 0;
            }
            cont++;
        } while (cont < x);
    }

    public static void imprimir(int soma) {
        System.out.println(soma);
    }
}
