package uri_1074;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        int n = 0;
        n = lerN(n);
        classificarValor(n);
    }

    public static int lerN(int val) {
        do {
            val = LER.nextInt();
        } while ((val < 0) || (val > 10000));
        return val;
    }

    public static int lerValores(int val) {
        val = LER.nextInt();
        return val;
    }

    public static void classificarValor(int n) {
        int num = 0;
        String classificacao = " ";

        for (int i = 0; i < n; i++) {

            num = lerValores(num);

            if (num < 0 && num % 2 == 0) {
                classificacao = "EVEN NEGATIVE";
            } else if (num < 0 && num % 2 != 0) {
                classificacao = "ODD NEGATIVE";
            } else if (num == 0) {
                classificacao = "NULL";
            } else if (num > 0 && num % 2 == 0) {
                classificacao = "EVEN POSITIVE";
            } else if (num > 0 && num % 2 != 0) {
                classificacao = "ODD POSITIVE";
            }
            imprimir(classificacao);
        }
    }

    public static void imprimir(String classificacao) {
        System.out.println(classificacao);
    }
}
