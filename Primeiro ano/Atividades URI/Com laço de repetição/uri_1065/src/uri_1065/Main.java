
package uri_1065;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        int pares = 0;
        pares = contarPares();
        imprimir(pares);
    }
    public static int contarPares(){
        int i = 1;
        int pares = 0;
        int num = 0;
       while(i <= 5){
           num = lerValores(num);
           if(num%2 == 0){
               pares++;
           }
          i++;
       }
       return pares;
    }
    public static int lerValores(int val){
        val = LER.nextInt();
        return val;
    }
    public static void imprimir(int pares){
        System.out.println(pares +" valores pares");
    }
}
