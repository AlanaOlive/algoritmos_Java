
package uri_1172;

import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        int vetor[] = new int[10];
        preencherVet(vetor);
        imprimir(vetor);
    }
    public static int lerValores(int val){
        val = LER.nextInt();
        return val;
    }
    public static int[] preencherVet(int vetor[]){
        int val = 0;
        for(int i = 0; i < vetor.length; i++){
           val = lerValores(val);
           if(val <= 0){
               vetor[i] = 1;
           }else{
               vetor[i] = val;
           }
        }
        return vetor;
    }
    public static void imprimir(int vetor[]){
         for(int i = 0; i < vetor.length; i++){
             System.out.println("X["+i+"] = " + vetor[i]);
         }
    }
}
