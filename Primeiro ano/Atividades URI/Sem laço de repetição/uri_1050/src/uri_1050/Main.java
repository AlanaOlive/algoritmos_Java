
package uri_1050;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
      int ddd = 0;
      int a = 61;
      int b = 71;
      int c = 11;
      int d = 21;
      int e = 32;
      int f = 19;
      int g = 27;
      int h = 31;
      String estado = "";
      
      
      ddd = lerDDD(ddd);
      estado = identifDDD(ddd, a, b, c, d, e, f, g, h);
      imprimir(estado);
    }
    public static int lerDDD(int ddd){
        ddd = LER.nextInt();
        return ddd;
    }
    public static String identifDDD(int ddd,int a, int b, int c, int d, int e, int f, int g, int h){
        String estado = "";
        if(ddd == a){
            estado = "Brasilia";
        } 
        if(ddd == b){
            estado = "Salvador";
        }
        if(ddd == c){
            estado = "Sao Paulo";
        }
        if(ddd == d){
            estado = "Rio de Janeiro";
        }
        if(ddd == e){
            estado = "Juiz de Fora";
        }
        if(ddd == f){
            estado = "Campinas";
        }
        if(ddd == g){
            estado = "Vitoria";
        }
        if(ddd == h){
            estado = "Belo Horizonte";
        }
        if((ddd != a) && (ddd != b) && (ddd != c) && (ddd != d) && (ddd != e) && (ddd != f) && (ddd != g) && (ddd != h)){
           estado = "DDD nao cadastrado"; 
        }
               return estado;
    }
    public static void imprimir(String estado){
        System.out.println(estado);
    }
}
