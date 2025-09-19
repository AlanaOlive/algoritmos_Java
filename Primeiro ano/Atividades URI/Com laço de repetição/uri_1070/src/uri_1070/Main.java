package uri_1070;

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
        classificarImpar(x);
    }

    public static int lerX(int x) {
        do {
            x = LER.nextInt();
        } while (x <= 0);
        return x;
    }

    public static void classificarImpar(int x) {
        int i2 = 0;
        i2 = x;
        for (int i = 0; i < 12; i++) {
            if (i2 % 2 == 1) {
                imprimir(i2);
            }
            i2++;
        }
    }

    public static void imprimir(int impar) {
        System.out.println(impar);
    }
}
