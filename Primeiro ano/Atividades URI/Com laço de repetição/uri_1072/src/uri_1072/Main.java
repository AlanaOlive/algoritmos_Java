
package uri_1072;

import static java.lang.Math.pow;
import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class Main {

   final static Scanner LER = new Scanner(System.in);
   
    public static void main(String[] args) {
       int x = 0;
       x = lerX(x);
        verificarIntervalo(x);
    }
    public static int lerX(int x){
        do{
            x = LER.nextInt();
        }while(x < pow(-10,7)|| x > pow(10,7));
        return x;
    }
    public static int lerValores(int val){
        val = LER.nextInt();
        return val;
    }
    public static void verificarIntervalo(int x){
        int i = 1;
        int y = 0;
        int a = 0;
        int b = 0;
        do{
            y = lerValores(y);
            if(y >= 10 && y <= 20){
                a++;
            }else{
                b++;
            }
            i++;
        }while(i <= x);
        imprimir1(a);
        imprimir2(b);
    }
    public static void imprimir1(int a){
        System.out.println(a + " in");
    }
    public static void imprimir2(int b){
        System.out.println(b+ " out");
    }
}
