
package uri_1075;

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
        verificarResto(n);
        
    }
    public static int lerN(int val){
        val = LER.nextInt();
        return val;
    }
    public static void verificarResto(int n){
        final int X = 10000;
        for(int i = 1; i <= X; i++){
            if(i%n == 2){
                imprimir(i);
            }
        }
    }
    public static void imprimir(int i){
        System.out.println(i);
    }
}
