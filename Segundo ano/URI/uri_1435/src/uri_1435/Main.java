
package uri_1435;

import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);
    static int ordem = 1;
    public static void main(String[] args) {
       while(ordem != 0){
           ordem = ler(ordem);
           int mat[][] = new int[ordem][ordem];
           mat = preencherMat(mat);
           imprimir(mat);
       }
    }
    public static int ler(int val){
        val = LER.nextInt();
        return val;
    }
    public static int[][] preencherMat(int mat[][]){
        
        return mat;
    }
    public static void imprimir(int mat [][]){
         for(int i = 0; i < mat.length;i++){
            for(int j = 0;j < mat.length;j++){
                System.out.print(mat[i][j]+" ");
                
            }
            System.out.print("\n");
        }
    }
}
