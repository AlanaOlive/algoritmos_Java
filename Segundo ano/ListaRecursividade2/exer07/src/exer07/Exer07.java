
package exer07;
import java.util.Random;
import java.util.Scanner;
public class Exer07 {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n = 0;
        Random ger = new Random();
        n  = sc.nextInt();
        int[] v = new int[n];
        for(int i = 0; i < v.length;i++){
            v[i] = ger.nextInt(50);
        }
        impri(v);
        int i  = v.length -1;
        int j = 0;
        v = convrt(v, i, j);
        impr(v);
        
    }
    static int[] convrt(int[]v, int i, int j){
        int a = 0;        
        if(i > (v.length / 2)){
            a = v[i];
            v[i] = v[j]; 
            v[j] = a;
            return convrt(v,i-1,j+1);           
        }
        return v;
    }
    static void impr(int v[]){
         System.out.println("Vetor invertido");
        for(int i = 0; i < v.length;i++){            
            System.out.print(v[i] + " ");
        }
        System.out.println("");
    }
    static void impri(int v1[]){
         System.out.println("Vetor original");
        for(int i = 0; i < v1.length;i++){            
            System.out.print(v1[i] + " ");
        }
        System.out.println("");
    }
}
