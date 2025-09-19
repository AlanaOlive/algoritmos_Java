package uri_1040;

import java.util.Scanner;

/**
 *
 * @author ALANA
 */
public class Main {

    final static Scanner LER = new Scanner(System.in);

    public static void main(String[] args) {
        float n1 = 0f;
        float n2 = 0f;
        float n3 = 0f;
        float n4 = 0f;
        float media = 0f;

        n1 = lerValores(n1);
        n2 = lerValores(n2);
        n3 = lerValores(n3);
        n4 = lerValores(n4);
        media = calcularMedia(n1, n2, n3, n4);
        
        avaliar(media);
       
    }

    public static float lerValores(float val) {
        val = LER.nextFloat();
        return val;
    }

    public static float calcularMedia(float n1, float n2, float n3, float n4) {
        float media = 0f;
        media = ((n1 * 2) + (n2 * 3) + (n3 * 4) + (n4 *1)) / 10;
        return media;
    }

    public static void avaliar(float media) {
        
        if (media >= 7.0) {
            imprimirMedia(media);
            imprimirAprovado();
        }
        if (media < 5.0) {
            imprimirMedia(media);
            imprimirReprovado();
        }
        else{
            imprimirMedia(media);
            avaliarExame(media);
        }
    }
    

    public static void avaliarExame(float media) {
        float notaExame = 0f;
        float mediaExame = 0f;
        
        notaExame = lerValores(notaExame);
        mediaExame = calcularMediaExame(media, notaExame);
        
        if (mediaExame >= 5.0) {
            imprimirCasoExameAprovado(mediaExame, notaExame);
        } else if (mediaExame <= 4.9) {
            imprimirCasoExameReprov(mediaExame, notaExame);
        }
    }

    public static float calcularMediaExame(float media, float notaExame) {
        float mediaExame = 0f;
        mediaExame = (media + notaExame) / 2;
        return mediaExame;
    }
    public static void imprimirMedia(float media){
        System.out.format("Media: %.1f\n", media);
    }
    public static void imprimirAprovado() {
        System.out.println("Aluno aprovado.");
        
    }
    public static void imprimirReprovado() {
        System.out.println("Aluno reprovado.");
        
    }

    public static void imprimirCasoExameAprovado(float mediaExame, float notaExame) {
        System.out.println("Aluno em exame.");
        System.out.format("Nota do exame: %.1f\n",notaExame);
        System.out.println("Aluno aprovado.");
        System.out.format("Media final: %.1f\n", mediaExame);

    }
     public static void imprimirCasoExameReprov(float mediaExame, float notaExame) {
        System.out.println("Aluno em exame.");
        System.out.format("Nota do exame: %.1f\n",notaExame);
        System.out.println("Aluno reprovado.");
        System.out.format("Media final: %.1f\n", mediaExame);

    }
}
