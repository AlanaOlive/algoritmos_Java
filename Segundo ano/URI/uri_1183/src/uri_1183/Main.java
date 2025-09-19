package uri_1183;

import java.util.Scanner;

public class Main {

    final static Scanner sc = new Scanner(System.in);
    final static int M = 4;
    final static int N = 4;

    public static void main(String[] args) {
        char t = ' ';
        t = lerT(t);
        float mat[][] = new float[M][N];
        mat = lerMat(mat);
        float resultado = 0f;
        if (t == 'S') {
            resultado = calcularS(mat);
        } else {
            resultado = calcularM(mat);
        }
        imprimir(resultado);
    }

    public static char lerT(char t) {
        t = sc.next().charAt(0);
        return t;
    }

    public static float[][] lerMat(float mat[][]) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat.length; j++) {
                mat[i][j] = sc.nextFloat();
            }
        }
        return mat;
    }

    public static float calcularS(float mat[][]) {
        int aux = 0;
        float soma = 0f;
        do {
            for (int i = 0; i < mat.length; i++) {
                for (int j = aux + 1; j <= mat.length - 1; j++) {
                    soma += mat[i][j];
                }
                aux++;
            }
        } while (aux < mat.length - 1);
        return soma;
    }

    public static float calcularM(float mat[][]) {
        int aux = 0;
        int numr = 0;
        float s = 0f;
        float media = 0f;
        do {
            for (int i = 0; i < mat.length; i++) {
                for (int j = aux + 1; j <= mat.length - 1; j++) {
                    s += (mat[i][j]);
                }
                aux++;
            }

        } while (aux < mat.length - 1);
        numr = ((M * N) - M) / 2;
        media = (float) s / numr;
        return media;
    }

    public static void imprimir(float resultado) {
        System.out.format("%.1f\n", resultado);
    }
}
