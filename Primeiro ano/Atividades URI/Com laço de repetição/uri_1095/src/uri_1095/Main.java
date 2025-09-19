
package uri_1095;

/**
 *
 * @author Alana
 */
public class Main {

    
    public static void main(String[] args) {
        final int a1 = 3;
        final int a2 = 5;
        
        imprimirProgressoes(a1, a2);
    }
    public static void declararProgressoes(int a1, int a2){
        
    }
    public static void imprimirProgressoes(int a1, int a2){
         int i = 1;
         int j = 60;
        do{
            System.out.println("I=" + i +" J=" + j);
            i+= a1;
            j-= a2;
        }while(j >= 0);
        
    }
}
