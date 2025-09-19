
package uri_2006;

import java.util.Scanner;


public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        final int COMPET = 5;
        int qtdAcertos = 0;
        int vetor[] = new int[COMPET];
        int tipoCha = 0;
        tipoCha = lerValores(tipoCha);
        vetor = preencherVetor(vetor);
        qtdAcertos = verificarCha(vetor, tipoCha);
        imprimir(qtdAcertos);
    }
    public static int lerValores(int val){
        do{
            val = LER.nextInt();
        }while(val < 1 || val > 5);
        return val;
    }
    public static int [] preencherVetor(int vetor[]){
        for(int i = 0; i < vetor.length;i++){
            vetor[i] = lerValores(vetor[i]);
        }
        return vetor;
    }
    public static int verificarCha(int vetor[], int tipoCha){
        int qtdAcertos = 0;
        for(int i = 0; i < vetor.length;i++){
            if(vetor[i] == tipoCha){
                qtdAcertos++;
            }
        }
        return qtdAcertos;
    }
    public static void imprimir(int qtd){
        System.out.println(qtd);
    }
}
