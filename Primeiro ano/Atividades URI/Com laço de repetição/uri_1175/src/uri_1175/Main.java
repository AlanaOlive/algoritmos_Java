
package uri_1175;

import java.util.Scanner;

public class Main {

   final static Scanner LER = new Scanner(System.in);
   
    public static void main(String[] args) {
        int vetor1[] = new int[20];
        int vetor2[] = new int[20];
        vetor1 = preencherVetor1(vetor1);
        vetor2 = ordenarVetor2(vetor1, vetor2);
        imprimir(vetor2);
    }
    public static int lerValores(int val){
        val = LER.nextInt();
        return val;
    }
    public static int [] preencherVetor1(int vetor1[]){
        int x = 0;
        for(int i = 0; i < vetor1.length; i++){
            x = lerValores(x);
            vetor1[i] = x;
        }
        return vetor1;
    }
    public static int[] ordenarVetor2(int vetor1[], int vetor2[]) {
        int iVet2 = 0;
        int iVet1 = 19;                       
            do {
                vetor2[iVet2] = vetor1[iVet1];
                iVet2++;
                iVet1--;
            } while (iVet2 < vetor1.length);
        
       return vetor2;
    }
    public static void imprimir(int vetor2 []){
        for(int i = 0; i < vetor2.length;i++){
            System.out.println("N[" +i+"] = " + vetor2[i]);
        }
    }
}