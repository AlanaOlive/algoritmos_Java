
package uri_1151;

import java.util.Scanner;

/**
 *
 * @author Aluno
 */
public class Main {
    
    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        int n = 0;
        n = lerN(n);
        imprimir(n);
    }
    public static int lerN(int n){
        do{
            n = LER.nextInt();
        }while(n < 0 || n > 45);
        return n;
    }
    public static void imprimir(int n) {
        int fib1 = 0;
        int fib2 = 1;
        int fibn = 0;           
    
        if (n == 1) {
            System.out.print(fib1);
        } else if (n == 2) {
            System.out.print(fib1);
            System.out.print(" " +fib2);
        } else {
                 System.out.print(fib1);
                 System.out.print(" " +fib2);
            for (int i = 0; i < n -2; i++) {
                
                fibn = fib1 + fib2;
                System.out.print(" " + fibn);
                
                fib1 = fib2;
                fib2 = fibn;
            }

        }
    }
}