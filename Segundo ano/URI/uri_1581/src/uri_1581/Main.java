
package uri_1581;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        int n = 0;
        n = sc.nextInt();
        String str = "";
        for(int i = 0;i < n; i++){
            int k = 0;
            k = sc.nextInt();
            String [] idiomas = new String[k];
            for(int j = 0; j < k; j++){
                idiomas[j] = sc.next();                
            }
            str = verificar(idiomas);
            System.out.println(str);
        }
    }
    public static String verificar(String [] idiomas){
        String s = "";
        String aux = idiomas[0];
        int x = 0;
        for(int i = 0; i < idiomas.length;i++){
            if(aux.equals(idiomas[i])){
                x++;
            }
        }
        if(x == idiomas.length){
            s = aux;
        }else{
            s = "ingles";
        }
        return s;
    }
}
