
package uri_1154;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        receberIdades();
        
        
    }
    public static int lerIdade(int x){
        x = LER.nextInt();
        return x;
    }
    public static void receberIdades(){
        int idade = 0;
        int i = 1;
        int cont = 0;
        int total = 0;
        float media = 0f;
        while(i >=1){
            idade = lerIdade(idade);
            i = idade;            
           if(idade >= 1){
               total += idade;
                cont++;
           }           
        }
        media = calcularMedia(total, cont);
        imprimir(media);
    }
    public static float calcularMedia(int total, int cont){
        float media = 0f;
        media = (float) total/cont;
        return media;
    }
    public static void imprimir(float media){
        System.out.format("%.2f\n", media);
    }
}
