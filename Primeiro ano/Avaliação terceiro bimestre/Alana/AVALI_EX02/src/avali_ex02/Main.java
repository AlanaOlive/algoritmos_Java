
package avali_ex02;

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
        calcularFatorial(n);
        
        
    }
    public static int lerN(int n){
        do{
            n = LER.nextInt();
            
        }while(n < 0 || n > 13);
        return n;
    }
    public static void calcularFatorial(int n){
        int fatorial = 0;
        int i = n;
        int x = 1;
        do{
            
            x = x * i;
            i--;
            
        }while(i > 1);
        fatorial = x;
        imprimir(fatorial);
    }
    public static void imprimir(int fatorial){
        System.out.println(fatorial);
    }
}
