package uri_2189;

import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        int i = 1;
        int n = 1;
        while (n != 0) {            
            n = lerN(n);
            if(n == 0){
                break;
            }
            int vencedor = 0;
            int vetor[] = new int[n];
            vetor = preencherVet(vetor);
            vencedor = encontrarVenc(vetor);            
            imprimir(i, vencedor);
            i++;
        }
    }

    public static int lerN(int n) {
        do {
            n = LER.nextInt();
        } while (n < 0 || n > 10000);
        return n;
    }

    public static int[] preencherVet(int vetor[]) {
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = LER.nextInt();
        }
        return vetor;
    }

    public static int encontrarVenc(int vetor[]) {
        int vencedor = 0;
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] == i + 1) {
                vencedor = vetor[i];
            }
        }
        return vencedor;
    }

    public static void imprimir(int i, int vencedor) {
        System.out.println("Teste " + i);
        System.out.println(vencedor);
        System.out.println();
    }
}
