
package exe02;
import java.util.Scanner;
import java.util.Random;
public class Exe02 {

    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
     Random ger = new Random();
     int n = 0;
     
     n = sc.nextInt();
     int[] vet = new int[n];
     for(int i = 0; i < n; i++){
         vet[i] = ger.nextInt(30);
        }
     int maior = vet[n-1];
        impr(vet);
        maior = pesq(vet, maior, n -1);
        System.out.println("Maior valor: " + maior);
    }

    public static int pesq(int[]v, int m, int i){        
        if(i >= 0){
            if(v[i] > m){
                m = v[i];
                return pesq(v,m, i - 1);
            } 
            else{
                return pesq(v, m, i -1);
            }
        }
        return m;
    }        
    public static void impr(int[]v){
        for(int i = 0; i < v.length;i++){
            System.out.println(v[i]);
    }
}
}