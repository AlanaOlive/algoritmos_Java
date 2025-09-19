
package uri_1067;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        int a = 0;
        a = lerA(a);
        encontrarImpar(a);
    }
    public static int lerA(int val){
        do{
            val = LER.nextInt();
        }while(val < 1 || val > 10000);
        return val;
    }
    public static void encontrarImpar(int a){
        int i = 1;
        do{
            if(i%2 == 1){
                imprimir(i);
            }
            i++;
        }while(i <= a);
    }
    public static void imprimir(int i){
        System.out.println(i);
    }
}
