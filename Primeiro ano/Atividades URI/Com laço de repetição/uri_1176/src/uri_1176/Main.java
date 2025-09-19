
package uri_1176;

import java.util.Scanner;


public class Main {

    final  static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        int t = 0;                       
        t = lerVal(t);
        long fibonacci[] = new long[61];
        fibonacci = preencherFib(fibonacci);
        verificarPosicao(fibonacci, t);
    }
    public static int lerVal(int val){
        val = LER.nextInt();
        return val;
        
    }
    public static long [] preencherFib(long fibonacci[]){
       fibonacci[0] = 0;
       fibonacci[1] = 1;
        for(int i = 0, i2 = 1, i3 = 2; i3 < fibonacci.length; i++, i2++, i3++){
            fibonacci[i3] = fibonacci[i] + fibonacci[i2];           
        }        
        return fibonacci;
    }
    public static void verificarPosicao(long fibonacci[], int t){
        int n = 0;  
        long aux = 0;
        for(int i = 0; i < t; i++){
             int i2 = 0;
            n = lerVal(n);
             do{                 
                 if(n == i2){
                     aux = fibonacci[i2];
                     imprimir(n, fibonacci, i2);
                     break;
                 }else{
                     i2++;
                 }
             }while(i2 < fibonacci.length);
             
        }               
    }
    public static void imprimir(int n, long fibonacci[], int i2){
        System.out.println("Fib(" + i2 + ") = " + fibonacci[i2]);
    }
}
