
package uri_1066;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        final int X = 5;
        classificar(X);
    }
    public static int lerValores(int val){
        val = LER.nextInt();
        return val;
    }
    public static void classificar(int x){
        int i = 0;
        int num = 0;
        int pares = 0;
        int imp = 0;
        int posi = 0;
        int neg = 0;
        while(i < x){
            num = lerValores(num);
            if(num %2 == 0){
                pares++;
            }else if(num %2 != 0){
                imp++;
            }
            if(num > 0){
                posi++;
            }else if(num < 0){
                neg++;
            }
            i++;
        } 
        imprimir(pares, imp, posi, neg);
    }
    public static void imprimir(int pares, int imp, int posi, int neg){
        System.out.println(pares + " valor(es) par(es)");
        System.out.println(imp + " valor(es) impar(es)");
        System.out.println(posi +" valor(es) positivo(s)");
        System.out.println(neg +" valor(es) negativo(s)");
    }
}
