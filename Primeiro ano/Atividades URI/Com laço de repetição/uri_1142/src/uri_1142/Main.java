
package uri_1142;

import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        int n = 0;
        n = lerN(n);
        imprimirMultiplos(n);
    }
    public static int lerN(int n){
        n = LER.nextInt();
        return n;
    }
    public static void imprimirMultiplos(int n){
        int i = 1;
        int i2 = 0;
        do{
           if(i %4 == 0){
               System.out.println("PUM");
           }else{
               System.out.print(i+ " ");
           }
            
            i++;
            i2++;
        }while(i2 < n * 4);
    }
}
