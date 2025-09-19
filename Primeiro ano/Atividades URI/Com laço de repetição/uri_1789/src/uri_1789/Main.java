
package uri_1789;

import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
      int n = 0;
      preencherVetor(n);
    }
    public static int lerCasos(int n){
        do{
            n = LER.nextInt();
        }while(n < 0 || n > 500);
        return n;
    }
    public static int lerVelocidade(int v){
        do{
            v = LER.nextInt();
        }while(v < 1 || v > 50);
        return v;
    }
    public static void preencherVetor(int n){
        while(LER.hasNext()){
            n = lerCasos(n);
            int vetor[] = new int[n];
            for(int i = 0; i < vetor.length;i++){
                vetor[i] = lerVelocidade(vetor[i]);                
            }
            verificarVelocidade(vetor);
        }
    }
    public static void verificarVelocidade(int vetor[]){
        int nivel = 0;
        int maior = vetor[0];
        final int NIVEL1 = 10;
        final int NIVEL2 = 20;        
        for(int i = 0; i < vetor.length;i++){
            if(vetor[i] > maior){
                maior = vetor[i];
            }
        }
        for(int i = 0; i < vetor.length;i++){
            if(maior < NIVEL1){
                nivel = 1;
            }
            if(maior >= NIVEL1 && maior < NIVEL2){
                nivel = 2;
            }
            if (maior >= NIVEL2){
                nivel = 3;
            }            
        }
        imprimir(nivel);        
    }
    public static void imprimir(int nivel){
        System.out.println(nivel);
    }
}
