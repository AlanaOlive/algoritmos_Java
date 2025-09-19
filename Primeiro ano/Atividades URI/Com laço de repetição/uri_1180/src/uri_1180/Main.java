
package uri_1180;

import java.util.Scanner;


public class Main {
    
    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        int n = 0;
        n = lerN(n);
        int vetor [] = new int [n];
        preencherVetor(n, vetor);
        encontrarMnr(vetor);
        
    }
    public static int lerN(int n){
        do{
            n = LER.nextInt();
        }while(n > 1000 || n <= 1);
        return n;
    }
    public static int lerVetor(int x){
        x = LER.nextInt();
        return x;        
    }
    public static int[] preencherVetor(int n, int vetor[]){
        int aux = 0;
        for(int i = 0; i < vetor.length; i++){
            aux = lerVetor(aux);
            vetor[i] = aux;
        }
        return vetor;
    }
    public static void encontrarMnr(int vetor[]){
        int menor = vetor[0];
        int posicao = 0;
        int i = 0;
        do{
            if(vetor[i] < menor){
                menor = vetor[i]; 
                posicao = i;
            }
            i++;
        }while(i < vetor.length);
        imprimir(menor, posicao);
    }
    public static void imprimir(int menor, int posicao){
        System.out.println("Menor valor: " + menor );
        System.out.println("Posicao: " + posicao);
    }
}
