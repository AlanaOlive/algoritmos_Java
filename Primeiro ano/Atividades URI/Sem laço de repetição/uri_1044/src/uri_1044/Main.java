
package uri_1044;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {
    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        int a = 0;
        int b = 0;
        float resto1 = 0f;
        float resto2 = 0f;
        String m = "";
        
        a = lerValores(a);
        b = lerValores(b);
        resto1 = calcularResto1(a, b);
        resto2 = calcularResto2(a, b);
        m = verificarMultiplo(resto1, resto2);
        imprimir(m);
    }
    public static int lerValores(int val){
        val = LER.nextInt();
        return val;
    }
    public static float calcularResto1(int a, int b){
        float resto = 0f;
        resto = b%a;
        return resto;
    }
    public static float calcularResto2(int a, int b){
        float resto = 0f;
        resto = a%b;
        return resto;
    }
    public static String verificarMultiplo(float resto1, float resto2){
        String a = "";
        if ((resto1 == 0)|| (resto2 ==0)){
            a = "Sao Multiplos";
            
        }else{
            a = "Nao sao Multiplos";
            
        }
       return a;
    }
    public static void imprimir(String a){
        System.out.println(a);
    }
    
}
