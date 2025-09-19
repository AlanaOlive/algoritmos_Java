
package uri_1059;

import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        final int A = 100;
        classificar(A);
    }
    public static void classificar(int a){
        int i = 1;
        int resto = 0;
        do{
            resto = verifiacarPares(i);
            if(resto == 0){
                imprimir(i);
                
            }i++;
    }while(i <= a);
    }
    public static int verifiacarPares(int i){
        int resto = 0;
        resto = i%2;
        return resto;
}
    public static void imprimir(int i){
        System.out.println(i);
    }
}