
package uri_1050;

import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
    
    public static void main(String[] args) {
        int cod = 0;
        cod = lerCodigo(cod);
        verificarDDD(cod);
    }
    public static int lerCodigo(int cod){
        cod = LER.nextInt();
        return cod;
    }
    public static void verificarDDD(int cod){
        String cidade = " ";
        switch(cod){
            case 61:{
                cidade = "Brasilia";
                break;
            }
            case 71:{
                cidade = "Salvador";
                break;
            }
            case 11:{
                cidade = "Sao Paulo";
                break;
            }
            case 21:{
                cidade = "Rio de Janeiro";
                break;
            }
            case 32:{
                cidade = "Juiz de Fora";
                break;
            }
            case 19:{
                cidade = "Campinas";
                break;
            }
            case 27:{
                cidade = "Vitoria";
                break;
            }
            case 31:{
                cidade = "Belo Horizonte";
                break;
            }
            default:
                cidade = "DDD nao cadastrado";
        }
        imprimir(cidade);
    }
    public static void imprimir(String cidade){
        System.out.println(cidade);
    }
}
