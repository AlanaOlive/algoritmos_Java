
package uri_1534;

import java.util.Scanner;

public class Main {
    final static Scanner LER = new Scanner(System.in);
    static int n = 0;
    public static void main(String[] args) {
        while(LER.hasNext()){
            n = ler(n);
            int mat[][] = new int[n][n];
            mat = preencherMt(mat);
            imprimir(mat);
        }
    }
    public static int ler(int val){
        do{
            val = LER.nextInt();
        }while(val < 3 || val >= 70);
        return val;
    }
    public static int[][] preencherMt(int mat[][]){
        for(int i = 0; i < mat.length;i++){
            for(int j = 0; j < mat.length;j++){
                if(i == j){
                    mat[i][j] = 1;
                }
                if(i == (n - j)){
                    mat[i][j] = 1;
                }
                if(i == (n - j -1)){
                    mat[i][j]= 2;
                }
                if(i != j && i!= (n - j - 1)){
                    mat[i][j] = 3;
                }
            }
        }
        return mat;
    }
    public static void imprimir(int mat[][]){
        for(int i = 0;i < mat.length;i++){            ;
            for(int j = 0; j < mat.length;j++){
                System.out.print(mat[i][j]);
            }
            System.out.printf("\n");
        }
        
    }
}
