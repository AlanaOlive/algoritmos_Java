package uri_1179;

import java.util.Scanner;

public class Main {
    
    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        int impar[] = new int[5];
        int par[] = new int[5];
        preencherVetores(impar, par);
    }

    public static int lerValores(int val) {
        val = LER.nextInt();
        return val;
    }

    public static void preencherVetores(int impar[], int par[]) {
        final int CONST = 15;
        int aux = 0;
        for (int i = 0, i2 = 0, i3 = 0; i < CONST; i++) {
            aux = lerValores(aux);
           if (aux % 2 == 0) {
                par[i2] = aux;
                i2++;                
            } else if (aux % 2 != 0) {
                impar[i3] = aux;
                i3++;
            }
            if (i2 > par.length - 1) {
                imprimirPar(par);                
                i2 = 0;
                zerarVetor(par);
            }
            if (i3 > impar.length - 1) {
                imprimirImpar(impar);
                i3 = 0;
                zerarVetor(impar);
            }
        }
        imprimirImpar(impar);
        imprimirPar(par);
    }

    public static void imprimirPar(int par[]) {
        for (int i = 0; i < par.length; i++) {
            if(par[i] != 0){
            System.out.println("par[" + i + "] = " + par[i]);
        }}
    }

    public static void zerarVetor(int vet[]) {
        for (int i = 0; i < vet.length; i++) {
            vet[i] = 0;
        }
    }
    
    public static void imprimirImpar(int impar[]) {
        for (int i = 0; i < impar.length; i++) {
            if(impar [i] != 0){
            System.out.println("impar[" + i + "] = " + impar[i]);
        }}
    }
}
