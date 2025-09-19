
package uri_1796;

import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        char respostas = ' ';
        int q = 0;
        q = lerQ(q);
        int vet[] = new int[q];
        vet = preencherVet(vet);
        respostas = verificar(vet);
        imprimir(respostas);
    }
    public static int lerQ(int q){
        do{
            q = LER.nextInt();
        }while(q < 4 || q > 233000);
        return q;
    }
    public static int lerVal(int val){
        do{
            val = LER.nextInt();
        }while(val < 0 || val > 1);
        return val;
    }
    
    public static int[] preencherVet(int vet[]){
        for(int i = 0; i < vet.length;i++){
            vet[i] = lerVal(vet[i]);
        }
        return vet;
    }
    public static char verificar(int vet[]){
        char a = ' ';
        int auxS = 0;
        int auxN = 0;
        for(int i = 0; i < vet.length;i++){
            if(vet[i] == 0){
                auxS++;
            }else{
                auxN++;
            }
        }
        if(auxS > auxN){
            a = 'Y';
        }
        if(auxN > auxS){
            a = 'N';
        }
        if(auxN == auxS){
            a = 'N';
        }
        return a;
    }
    public static void imprimir(char resp){
        System.out.println(resp);
    }
}
