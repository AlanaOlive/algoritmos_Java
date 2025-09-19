package uri1001;


import java.util.Scanner;

public class Main {
 final static Scanner ler= new Scanner(System.in);
    public static void main(String[] args){
 
        int a = 0;
        int b = 0;
        int x = 0;
        
        a = lerValores(a);
        b = lerValores(b);
        x = somar(a, b);
        
        imprimirResultado(x);
    }
 public static int lerValores(int var){
     var = ler.nextInt();
     return var;
 }
 public static int somar(int a, int b){
     int resultado = 0;
     resultado = a + b;
     return resultado;
 }
 public static void imprimirResultado(int x){
 System.out.println("X = "+ x);
 }
}