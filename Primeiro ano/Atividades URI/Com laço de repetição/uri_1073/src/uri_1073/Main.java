
package uri_1073;

import static java.lang.Math.pow;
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
         encontrarPares(n);
    }
    public static int lerN(int var){
        var = LER.nextInt();
        return var;
    }
    public static void encontrarPares(int n){
        int y = 0;
        int i = 1;
        while(i <= n){
            if(i%2 == 0){
               y = calcularQuadrado(i);
                imprimir(i, y);
            }
            i++;
        }
    }
    public static int calcularQuadrado(int i){
        int quad = 0;
        quad = (int) pow(i,2);
        return quad;
    }
    public static void imprimir(int i, int y){
        System.out.println(i + "^2 = "+ y);
    }
}
