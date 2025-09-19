
package exeplo02laco;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

     final static Scanner  LER = new Scanner(System.in);
             
    public static void main(String[] args) {
    
        int num = 0;
        
        num = lerNum(num);
        lacoFor(num);
    }
    public static int lerNum(int n ){
        
        n = LER.nextInt();
        return n;
    }
    public static void lacoFor(int num){
        for(int i = num; i >= 0; i --){
            imprimir(i);
        }
    }
    
    
    public static void imprimir(int i){
        System.out.println(i);
    }
    
}


    

