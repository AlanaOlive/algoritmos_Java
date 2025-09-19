
package uri_2136;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class Main {

    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
       ArrayList<String> nomes = new ArrayList<String>();
       String aux = "a";
       for(int i = 0; !aux.equals("FIM");i++){           
           aux = sc.nextLine();
           if(!aux.equals("FIM")){
               nomes.add(aux);
           }           
       }
       for(int i = 0; i < nomes.size();i++){
           if(!nomes.get(i).contains("YES")){
               nomes.remove(i);
           }
       }
       Collections.sort(nomes);
       for(int i = 0; i < nomes.size(); i++){
           System.out.println(nomes.get(i));
       }
        System.out.println(" ");
        System.out.println(nomes.get(0));
    }
    
}
