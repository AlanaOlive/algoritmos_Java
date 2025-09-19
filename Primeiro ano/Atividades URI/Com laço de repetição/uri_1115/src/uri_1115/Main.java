
package uri_1115;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        verificarQuadrante();
    }
    public static int lerValores(int val){
        val = LER.nextInt();
        return val;
        
    }
    public static void verificarQuadrante(){
        int x = 0;
        int y = 0;
        String quadrante = " ";
        do{
            x = lerValores(x);
            y = lerValores(y);
            if(x > 0 && y > 0){
                quadrante = "primeiro";                
            }else if(x < 0 && y > 0){
                quadrante = "segundo";
            }else if(x < 0 && y < 0){
                quadrante = "terceiro";
            }else if(x > 0 && y < 0){
                quadrante = "quarto";
            }
            if( x == 0 || y == 0){
                break;
            }
            imprimir(quadrante);
        }while(x != 0 || y != 0);
    }
    public static void imprimir(String quadrante){
        System.out.println(quadrante);
    }
   
}
