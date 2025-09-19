
package avaliacao_ex01;

import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        int n = 0;
        preencherVetor(n);
    }
    public static int lerN(int n){       
           n = LER.nextInt();       
        return n;
    }
    public static int lerValores(int val){
        do{
            val = LER.nextInt();
        }while( val < 2 || val > 1000);
        return val;
    }
    public static void preencherVetor(int n){
       int suspeito = 0;
        do{
           n = lerN(n);
           int vet [] = new int[n];
           for(int i = 0; i < n; i++){
               vet[i] = lerValores(vet[i]);
           }     
           suspeito =  verificarSuspeito(vet, suspeito);
            imprimir(suspeito);
       }while(n != 0);
      
    }
    public static int verificarSuspeito(int vet[], int suspeito){        
        
        return suspeito;
    }
  
    public static void imprimir(int suspeito){
        System.out.println(suspeito);
    }
}
