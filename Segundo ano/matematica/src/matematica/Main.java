package matematica;

import java.util.Scanner;

public class Main {

    final static Scanner sc = new Scanner(System.in);
    static int n = 0;
    static int aux = 1;

    public static void main(String[] args) {

        int chave[][] = new int[2][2];
        int matInv[][] = new int[2][2];
        int adj = 0;
        int chaveInv[][] = new int[2][2];
        char vet1[] = {'#', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
        int vet2[] = {2, 3, 5, 7, 9, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 73, 83, 87, 97, 101, 103};

        //multiplicar matriz chave por frase numero
        System.out.println("Informe a quantidade de caracteres a ser armazenado");
        n = lerN(n);
        char matrizFrase[][] = new char[2][n / 2];
        int matNum[][] = new int[2][n];
        int matResul[][] = new int[2][n];
        int batataFinal[][] = new int[2][n];//batata final é A * C^-1 = B
        System.out.println("Informe a frase com um espaço em branco entre cada letra, e em maiúsculo");
        if (n % 2 != 0) {
            matrizFrase = matImpar(matrizFrase);
            chave = lerChave(chave);
            matNum = converterMatI(matrizFrase, matNum, vet2, vet1);
            matResul = multiplicarImpar(matNum, chave);//tem algo de errado aqui (POR CONTA DESSE ERRO TUDO PRA BAIXO FICA ERRADO -_-)
            System.out.println("Resultado A * B");
            imprimirResI(matResul);
            adj = calculaAdj(chave);
            matInv = inverter(chave);
            chaveInv = multiplicarInversa(adj, matInv);
            batataFinal = calcularMultFinal2(chaveInv, matResul);
            imprimirBatata2(batataFinal);
        } else {
            matrizFrase = matPar(matrizFrase);
            chave = lerChave(chave);
            matNum = converterMatP(matrizFrase, matNum, vet2, vet1);
            matResul = multiplicarPar(matNum, chave);//algo de errado aqui²
            System.out.println("Resultado de A * B");
            imprimirResP(matResul);
            adj = calculaAdj(chave);
            matInv = inverter(chave);
            chaveInv = multiplicarInversa(adj, matInv);
            batataFinal = calcularMultFinal1(chaveInv, matResul);
            imprimirBatata1(batataFinal);
        }
        

    }

    public static int lerN(int val) {
        val = sc.nextInt();
        return val;
    }

    public static int[][] lerChave(int chave[][]) {
        System.out.println("Informe a chave");
        for (int i = 0; i < chave.length; i++) {
            for (int j = 0; j < chave.length; j++) {
                chave[i][j] = sc.nextInt();
            }
        }
        return chave;
    }

    public static char[][] matImpar(char matrFras[][]) {
        char matAux[][] = new char[2][(n + aux) / 2];
        for (int i = 0, j = 0; i <= 1; i++) {
            for (; j < (n + aux) / 2; j++) {
                matAux[i][j] = sc.next().charAt(0);
            }
            j = 0;
        }
        return matAux;
    }

    public static char[][] matPar(char matFrase[][]) {
        char matAux[][] = new char[2][n / 2];
        for (int i = 0, j = 0; i <= 1; i++) {
            for (; j < n / 2; j++) {
                matAux[i][j] = sc.next().charAt(0);
            }
            j = 0;
        }
        return matAux;
    }

    public static int[][] converterMatI(char matFrase[][], int matNum[][], int vet2[], char vet1[]) {
        for (int i = 0; i <= 1; i++) {
            for (int j = 0; j < (n + aux) / 2; j++) {
                for (int k = 0; k < vet1.length; k++) {
                    if (matFrase[i][j] == vet1[k]) {
                        matNum[i][j] = vet2[k];
                    }
                }
            }
        }
        return matNum;
    }

    public static int[][] converterMatP(char matFrase[][], int matNum[][], int vet2[], char vet1[]) {
        for (int i = 0; i <= 1; i++) {
            for (int j = 0; j < n / 2; j++) {
                for (int k = 0; k < vet1.length; k++) {
                    if (matFrase[i][j] == vet1[k]) {
                        matNum[i][j] = vet2[k];
                    }
                }
            }
        }
        return matNum;
    }

    public static int[][] multiplicarPar(int matNum[][], int chave[][]) {
        int matR[][] = new int[2][n / 2];
        int s = 0;
        for (int i = 0; i <= matNum.length; i++) {
            for (int j = 0; j < n / 2; j++) {
                for (int k = 0; k < matNum.length; k++) {
                    s += chave[i][j] * matNum[k][j];
                }
                matR[i][j] = s;
                s = 0;
            }
        }
        return matR;
    }

public static int[][] multiplicarImpar(int matNum[][], int chave[][]){
        int matR[][] = new int[2][n + aux / 2];
        int s = 0;
        for (int i = 0; i <= matNum.length; i++) {
            for (int j = 0; j < n / 2; j++) {
                for (int k = 0; k < matNum.length; k++) {
                    s += chave[i][j] * matNum[k][j];
                }
                matR[i][j] = s;
                s = 0;
            }
        }
        return matR;
    }
    public static void imprimirResP(int matResul[][]){
        for(int i = 0; i <= 1; i++){
            for(int j = 0; j < n / 2; j++){
                System.out.print(matResul[i][j] + " ");
            }
            System.out.println(" ");
        }
    }
    public static void imprimirResI(int matResul[][]){
        for(int i = 0; i <= 1; i++){
            for(int j = 0; j < (n + aux)/ 2; j++){
                System.out.print(matResul[i][j] + " ");
            }
            System.out.println(" ");
        }
    }
    public static int calculaAdj(int chave[][]){
        int adj = 0;
        adj= 1  / (chave[0][0] * chave[1][1] * chave[0][1] * chave[1][1]);
        return adj;
    }
    public static int [][] inverter(int chave[][]){
        int matInv[][] = new int [2][2];
        matInv[0][0] = chave[1][1];
        matInv[0][1] = chave[1][0];
        matInv[1][1] = chave[0][0];
        matInv[1][0] = chave[0][1];
        return matInv;
    }
    public static int [][] multiplicarInversa(int adj, int matInv[][]){
        int chaveInv[][] = new int[2][2];
        for(int i = 0; i < chaveInv.length;i++){
            for(int j = 0; j < chaveInv.length; j++){
                chaveInv[i][j] = adj * matInv[i][j];
            }
        }
        return chaveInv;
    }
    //calculo da matric C pela inversa da chave se for par
    public static int[][] calcularMultFinal1(int chaveInv[][],int matResul[][]){
        int batataFinal[][] = new int [2][n];
        int matR[][] = new int[2][n / 2];
        int s = 0;
        for (int i = 0; i <= matResul.length; i++) {
            for (int j = 0; j < n / 2; j++) {
                for (int k = 0; k < matResul.length; k++) {
                    s += chaveInv[i][j] * matResul[k][j];
                }
                batataFinal[i][j] = s;
                s = 0;
            }
        }
        return batataFinal;
    }
    // se for impar
    public static int[][] calcularMultFinal2(int chaveInv[][],int matResul[][]){
        int batataFinal[][] = new int [2][n];
        int matR[][] = new int[2][n / 2];
        int s = 0;
        for (int i = 0; i <= matResul.length; i++) {
            for (int j = 0; j < (n + aux) / 2; j++) {
                for (int k = 0; k < matResul.length; k++) {
                    s += chaveInv[i][j] * matResul[k][j];
                }
                batataFinal[i][j] = s;
                s = 0;
            }
        }
        return batataFinal;
    }
    public static void imprimirBatata1(int batataFinal[][]){
        for(int i = 0; i <= 1; i++){
            for(int j = 0; j < n / 2; j++){
                System.out.print(batataFinal[i][j] + " ");
            }
            System.out.println(" ");
        }
    }
    public static void imprimirBatata2(int batataFinal[][]){
        for(int i = 0; i <= 1; i++){
            for(int j = 0; j < (n + aux)/ 2; j++){
                System.out.print(batataFinal[i][j] + " ");
            }
            System.out.println(" ");
        }
    }
}
