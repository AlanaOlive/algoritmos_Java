package uri_1174;

import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        float a[] = new float[100];
        preencherVetor(a);
    }
    public static float lerValores(float val){
        val = LER.nextFloat();
        return val;
    }
    public static float[] preencherVetor(float a[]){
       float aux = 0;
        for(int i = 0; i < a.length;i++){
            aux = lerValores(aux);
            a[i] = aux;
            if(a[i] <= 10){
                imprimir(a, i);
            }
        }
        return a;
    }
    public static void imprimir(float a[], int i){       
        System.out.println("A["+i+"] = " + a[i]);
       
    }
}
