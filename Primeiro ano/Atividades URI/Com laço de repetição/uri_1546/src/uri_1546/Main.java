
package uri_1546;

import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class Main {
    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
      int n = 0, k = 0;
      n = lerN(n);
        verificar(n, k);
    }
    public static int lerN(int n){
        do{
            n = LER.nextInt();
        }while(n < 1 || n > 100);
        return n;
    }
    public static int lerK(int k){
        do{
            k = LER.nextInt();            
        }while(k < 1 || k > 50);
        return k;
    }
    public static int lerCaso(int r){
        r = LER.nextInt();
        return r;
    }
    public static void verificar(int n, int k){
        String nome = "";
        int caso = 0;
        for(int i = 0; i < n; i++){
            k = lerK(k);
            for(int i2 =0; i2< k; i2++){
                caso = lerCaso(caso);
                switch(caso){
                    case 1 :
                      nome = "Rolien";
                      break;
                    case 2 :
                        nome = "Naej";
                        break;
                    case 3 :
                        nome = " Elehcim";
                        break;
                    case 4 :
                        nome = "Odranoel";
                        break;
                }
                imprimir(nome);
            }
        }
    }
    public static void imprimir(String nome){
        System.out.println(nome);
    }
}
