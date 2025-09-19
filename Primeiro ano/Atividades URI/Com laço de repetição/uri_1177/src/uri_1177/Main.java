
package uri_1177;

import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        int t = 0;
        int vetor[] = new int[1000];
        t = lerT(t);
        vetor = preencherVetor(t, vetor);
        imprimir(vetor);
    }
    public static int lerT(int t){
        do{
            t = LER.nextInt();
        }while(t < 1 || t > 50);
        return t;
    }
    public static int[] preencherVetor(int t, int vetor[]) {       
        int x = 0;        
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = x;
            x++;
            if(x > t -1){
                x = 0;
            }
        }
        return vetor;
    }
    public static void imprimir(int vetor[]){
        for(int i = 0; i < vetor.length;i++){
            System.out.println("N["+i+"] = " + vetor[i]);
        }
    }
}
