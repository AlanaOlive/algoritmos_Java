
package relogioexemplo;

/**
 *
 * @author ALUNO
 */
public class Main {
    
    public static void main(String[] args) {
        imprimir();
    }
    public static void imprimir(){
        for(int i = 0; i < 24;i++){
            for(int j = 0; j < 60; j++){
                for(int k = 0; k <60; k++){
                    System.out.println(i+":"+ j +":"+k);
                }
            }
        }
    }
}
