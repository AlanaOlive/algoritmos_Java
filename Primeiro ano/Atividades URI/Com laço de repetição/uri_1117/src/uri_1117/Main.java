package uri_1117;

import java.util.Scanner;

/**
 *
 * @author ALUNO
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        float media = 0f;
        float n1 = 0f;
        float n2 = 0f;
        
        n1 = lerNotas(n1);
        n2 = lerNotas(n2);
        media = calcularMedia(n1, n2);
        imprimirMedia(media);
    }

    public static float lerNotas(float n) {
        do {
            n = LER.nextFloat();
            if (n < 0 || n > 10){
                imprimirIvalida();
            }
                
        }while(n < 0 || n > 10);
        
        return n;
    }
    public static float calcularMedia(float n1, float n2) {
        float media = 0f;
        media = (n1 + n2) / 2;
        return media;
    }
    

    public static void imprimirIvalida() {
        System.out.println("nota invalida");
    }

    public static void imprimirMedia(float media) {
        System.out.println("media = " + media);
    }
}
