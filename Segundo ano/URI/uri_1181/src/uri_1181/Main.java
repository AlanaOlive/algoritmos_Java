package uri_1181;

import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);
    final static int M = 12;
    final static int N = 12;
    public static void main(String[] args) {
        int l = 0;
        char t = ' ';
        float resultado = 0f;
        float matriz[][] = new float[M][N];
        l = ler(l);
        t = lerT(t);
        matriz = preencherMat(matriz);
        if(t == 'S'){
            resultado = calcularS(matriz,l);
        }else{
            resultado = calcularM(matriz,l);
        }
        imprimir(resultado);
    }

    public static int ler(int val) {
        do {
            val = LER.nextInt();
        } while (val < 0 || val > 11);
        return val;
    }

    public static char lerT(char val) {
        val = LER.next().charAt(0);
        return val;
    }

    public static float[][] preencherMat(float mat[][]) {
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                mat[i][j] = LER.nextFloat();
            }
        }
        return mat;
    }

    public static float calcularS(float mat[][], int l) {
        float soma = 0f;        
            for (int j = 0; j < N; j++) {
                soma += mat[l][j];
            }        
        return soma;
    }

    public static float calcularM(float mat[][], int l) {
        float media = 0f;  
        float aux = 0f;
            for (int j = 0; j < N; j++) {
                aux += mat[l][j];
                media = (float) aux / N;
            }        
        return media;
    }
    public static void imprimir(float resultado){
        System.out.println(resultado);
    }
}
