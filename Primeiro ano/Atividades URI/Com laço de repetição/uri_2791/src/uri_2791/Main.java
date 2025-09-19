
package uri_2791;

import java.util.Scanner;

public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
       int copos[] = new int[4];
       copos = lerCopos(copos);
        verificar(copos);
    }
    public static int[] lerCopos(int copos[]){
      for(int i = 0; i < copos.length; i ++){
          copos[i] = LER.nextInt();
      }
      return copos;
    }
    public static void verificar(int copos[]){
        for(int i = 0; i < copos.length ; i ++){
            if(copos[i] == 1){
                imprimir(i);                
            }
        }
    }
    public static void imprimir(int i ){
        System.out.println(i + 1);
    }
}
