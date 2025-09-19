package operações_matrizes;

import java.util.Scanner;

public class Main {

    final static Scanner sc = new Scanner(System.in);
    static int n = 0;
    static int m = 0;
    static int operacao = 0;
   
    public static void main(String[] args) {
       
        operacao = lerTip(operacao);        
        n = lerTam();
        m = n;
       float[][] resultado = new float[m][n];
       verifCasos(resultado);
        imprimir(resultado);
    }

    public static int lerTip(int tipo) {
        tipo = sc.nextInt();
        return tipo;
    }

    public static int lerTam() {
        int n = 0;
        n = sc.nextInt();
        return n;
    }

    public static float[][] lerMat(float mat[][]) {
        for(int i = 0; i < mat.length;i++){
            for(int j=0; j < mat.length;j++){
                mat[i][j] = sc.nextFloat();
            }
        }
        return mat;
    }
    public static void verifCasos(float resultado[][]){
        switch (operacao){
            case 1:{
                resultado = calcularSoma(resultado);                 
                break;
            }
            case 2:{
                resultado = calcularMultEscalar(resultado);
                break;
            }
            case 3:{
                resultado = calcularMultMat(resultado);
                break;
            }            
            case 4:{
                resultado = calcularOposta(resultado);
                break;
            }
            case 5:{
                resultado = calcularInversa(resultado);
                break;
            }
            default:{
                resultado = calcularTrasnp(resultado);
            }
        }
        
    }
    public static float[][] calcularSoma(float resultado[][]){
        float matA[][] = new float[m][n];
        float matB[][] = new float[m][n];        
        matA = lerMat(matA);
        matB = lerMat(matB);
        for(int i = 0; i < m;i++){
            for(int j = 0;j < n;i++){
                resultado[i][j] = matA[i][j] + matB[i][j];
            }
        }
        return resultado;
    }
    public static float[][] calcularMultEscalar(float resultado[][]){
        int numr = 0;
        numr = lerTam();
        float mat[][] = new float[m][n];
        for(int i = 0; i < mat.length;i++){
            for(int j = 0; j < mat.length;j++){
                resultado[i][j] = numr * mat[i][j];
            }
        }
        return resultado;
    }
    public static float[][] calcularMultMat(float resultado[][]){
        float matA[][] = new float[m][n];
        float matB[][] = new float[m][n];        
        matA = lerMat(matA);
        matB = lerMat(matB);
        for (int cont = 0; cont < resultado.length; cont++) {
            for (int cont2 = 0; cont2 < resultado.length; cont2++) {
                for (int i = 0; i < matA.length; i++) {
                    for (int j = 0; j < matA.length; j++) {
                        for (int k = 0; k < matB.length; k++) {
                            for (int l = 0; l < matB.length; l++) {
                                resultado[cont][cont2] = matA[i][j] * matB[k][l];
                            }
                        }
                    }
                }
            }
        }  
        return resultado;
    }
    public static void imprimir(float resultado[][]){
        for(int i = 0;i < resultado.length;i++){
            for(int j = 0; j < resultado.length;j++){
                System.out.print(resultado[i][j] + " ");                
            }
            System.out.print("\n");
        }
    }
}
