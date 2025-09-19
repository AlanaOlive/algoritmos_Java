
package uri_1173;

import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
       int v = 0;
       int vetor[] = new int[10];
       v = lerV(v);
        preencherVetor(vetor, v);
         imprimir(vetor);
    }
    public static int lerV(int v){
        do{
            v = LER.nextInt();
        }while (v > 50);
            return v;
    }
    public static int[] preencherVetor(int vetor[], int v){      
       vetor[0] = v;       
       for(int i = 1;i < vetor.length;i++){           
            vetor[i] = (vetor[i-1] * 2);                       
        }
       return vetor;
        
    }
    public static void imprimir(int vetor[]){
         for(int i = 0;i < vetor.length;i++){                       
           System.out.println("N["+ i + "] = " + vetor[i]);            
        }
    }
}
