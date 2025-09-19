package tabuada;

import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class Tabuada {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        int n = 0;
        n = lerN(n);
        imprimir(n);
    }

    public static int lerN(int n) {
        do {
            n = LER.nextInt();
        } while (n < 0 || n > 1000);
        return n;
    }

    public static void imprimir(int n) {
        int resultado = 0;
        for (int a = 1; a <= n; a++) {
            for (int i2 = 1; i2 <= 10; i2++) {
                for (int i = 1; i <= 10; i++) {
                    resultado = calcTabuada(i2, i);
                    System.out.println(i2 + " x " + i + " = " + resultado);
                }
            }

        }
    
    }
    public static int calcTabuada(int i2, int i) {
        int r = 0;
        r = i2 * i;
        return r;
    }
   
}
