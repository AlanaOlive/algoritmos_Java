
package avali_ex04;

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
        imprimirDivisores(n);
    }
    public static int lerN(int n){
       n = LER.nextInt();
       return n;
    }
    public static void imprimirDivisores(int n){        
        for(int i = 1; i <= n; i++){
         if(n %i == 0){
             System.out.println(i);
         }   
        }
    }
}
