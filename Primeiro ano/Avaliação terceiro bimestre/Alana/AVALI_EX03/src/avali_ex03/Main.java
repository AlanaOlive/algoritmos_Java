package avali_ex03;

import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        int n = 0;
        n = lerN(n);
        verificarVencedor(n);
    }

    public static int lerN(int n) {
        do {
            n = LER.nextInt();

        } while (n < 0 || n > 10000);
        return n;
    }

    public static int lerVencedor(int x) {
        do {
            x = LER.nextInt();
        } while (x < 0 || x > 1);
        return x;
    }

    public static void verificarVencedor(int n) {        
        int x = 0;        
        while (n != 0) {
            int maria = 0;
             int jao = 0;           
            for (int i = 1; i <= n; i++) {
                 
                x = lerVencedor(x);
                if (x == 0) {
                    maria++;
                } else {
                    jao++;
                }                
            }
            imprimir(maria, jao);
             n = lerN(n);
        }
    }

    public static void imprimir(int maria, int jao) {
        System.out.println("Mary won " + maria + " times and John won " + jao + " times");
    }
}
