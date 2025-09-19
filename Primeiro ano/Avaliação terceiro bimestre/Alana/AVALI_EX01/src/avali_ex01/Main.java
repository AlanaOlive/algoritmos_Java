
package avali_ex01;

import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        int x = 0;
        int y = 0;
        x = lerValores(x);
        y = lerValores(y);
        final int NUM = 13;
        verificarMultiplos(NUM, x, y);
    }
    public static int lerValores(int val){
        val = LER.nextInt();
        return val;
    }
    public static void verificarMultiplos(int NUM, int x, int y){
        int soma = 0;  
        
        if(x < y){
            for(int i = x; i <= y;i++){
                if(i %NUM != 0){
                    soma += i;
                }
            }
        }else if(x > y){
            for(int i = x; i >= y; i--){
                if(i %NUM != 0){
                    soma += i;
                }
            }
        }else if(x == y){
            soma = 0;
        }
        imprimir(soma);
        
    }
    public static void imprimir(int soma){
        System.out.println(soma);
    }
}
