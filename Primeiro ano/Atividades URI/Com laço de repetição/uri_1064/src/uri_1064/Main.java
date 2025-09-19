
package uri_1064;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
       
       contarPositivos();
       
       
    }
    public static float lerValores(float val){
        val = LER.nextFloat();
        return val;
    }
    public static void contarPositivos(){
        int i = 0;
        int i2 = 1;
        float x = 0f;
        float media = 0f;
        float num = 0;
        do{
            num = lerValores(num);
            if(num > 0){
                i++;
                x+= num; 
            }
            i2++;
        }while(i2 <= 6);
        media = calcularMedia(x, i);
        imprimir(i);
        imprimirMedia(media);
        
    }
    public static float calcularMedia(float x, int i){
        float media = 0f;
        media =(float) (x/i);
        return media;
    }
    public static void imprimir(int positivos){
        System.out.println(positivos + " valores positivos");
        
    }
    public static void imprimirMedia(float media){
        System.out.format("%.1f\n",media);
    }
    }
    

