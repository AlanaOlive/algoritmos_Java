
package uri_1131;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        contarGrenais();
    }
    public static int lerNumeroDeGols(int var){
        var = LER.nextInt();
        return var;
    }
    public static int lerOpcao(int val){
        val = LER.nextInt();
        return val;
    }
    public static void contarGrenais(){
        int a = 0;
        int b = 0;
        int gremio = 0;
        int inter = 0;
        int empates = 0;
        int total = 0;
        int i = 1;
        String vencedor = " ";
        do{
            if(i == 1){
                a = lerNumeroDeGols(a);
                b = lerNumeroDeGols(b);
                if(a > b){
                    inter ++;
                }if(b > a){
                    gremio++;
                }else if(a == b){
                    empates++;
                }
                
                total++;
            }
            
            imprimirQ();
            i = lerOpcao(i);
        }while(i > 0 && i < 2);
          if(gremio > inter){
              vencedor = "Gremio venceu mais";
          }else if(inter > gremio){
              vencedor = "Inter venceu mais";
          }else if(inter == gremio){
              vencedor = "Nao houve vencedor";
          }
          imprimirResultado(total, inter, gremio, empates, vencedor);
    }
    public static void imprimirQ(){
        System.out.println("Novo grenal (1-sim 2-nao)");                
   }
    public static void imprimirResultado(int total, int inter, int gremio, int empates, String vencedor){
        System.out.println(total +" grenais");
        System.out.println("Inter:" + inter);
        System.out.println("Gremio:" + gremio);
        System.out.println("Empates:" + empates);
        System.out.println(vencedor);
    }
}
