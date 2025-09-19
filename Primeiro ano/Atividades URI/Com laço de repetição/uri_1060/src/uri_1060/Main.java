
package uri_1060;

import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
       int positivos = 0;
       positivos = contarPositivos();
        imprimir(positivos);
    }
    public static float lerValores(float val){
        val = LER.nextFloat();
        return val;
    }
    public static int contarPositivos(){
        int i = 0;
        int i2 = 1;
        float num = 0;
        do{
            num = lerValores(num);
            if(num > 0){
                i++;
            }
            i2++;
        }while(i2 <= 6);
        return i;
    }
    public static void imprimir(int positivos){
        System.out.println(positivos + " valores positivos");
    }
}
