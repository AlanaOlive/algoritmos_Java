
package exe_02;
/*tá relativamente certo, em nomes com junções (de,dos,da,etc)
imprimir espaços em branco no vetor, não sei como arrumar isso
*/
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static String entrada = " ";
    
    
    public static void main(String[] args) {
        entrada = ler();
        String[] saida = new String[entrada.length()];
        saida = formatar();
        imprimir(saida);
    }
    public static String ler(){
        String a = " ";
        a = sc.nextLine();
        return a;
    }
    public static String[] formatar() {
        String fom1 = entrada.toUpperCase();
        String[] vet = fom1.split(" ");
        String[] ret = new String[vet.length];
        int a = vet.length -1;
        String aux = " ";
        ret[0] = vet[a];
        for (int i = 0; i < vet.length -1; i++) {
            if (!"DE".equals(vet[i]) && !"DO".equals(vet[i]) && !"DA".equals(vet[i]) && !"E".equals(vet[i]) && !"DAS".equals(vet[i]) && !"DOS".equals(vet[i])) {
                aux = vet[i].substring(0,1);
                ret[i +1] = aux;
            }
        }        
        return ret;
    }
    public static void imprimir(String[] saida){
        System.out.print(saida[0] + "," );
        for(int i = 1; i < saida.length; i++){            
            System.out.print(saida[i] +  ".");
        }
    }
}
