
package uri_1046;

import java.util.Scanner;

/**
 *
 * @author Alana
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);
     
    public static void main(String[] args) {
        int inicio = 0;
        int fim = 0;
        int duracao = 0;
        final int DURACAO1_DIA = 24;
        
        inicio = lerHorarios(inicio);
        fim = lerHorarios(fim);
        duracao = calcularDuracao(inicio, fim, DURACAO1_DIA);
        imprimir(duracao);
        
    }
    public static int lerHorarios(int val){
        val = LER.nextInt();
        return val;
    }
    public static int calcularDuracao(int inicio, int fim, int DURACAO1_DIA){
        int duracao = 0;
        if(fim < 12){
            duracao = (DURACAO1_DIA - inicio) + fim;
        }if (fim >= 12){
            duracao = fim - inicio;
        }if(fim == inicio){
            duracao = DURACAO1_DIA;
        }
        return duracao;
    }
    public static void imprimir(int duracao){
        System.out.println("O JOGO DUROU " + duracao + " HORA(S)");
    }
    }
