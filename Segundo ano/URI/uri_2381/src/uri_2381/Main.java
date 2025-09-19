
package uri_2381;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
public class Main {

    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        ArrayList<String> alunos = new ArrayList();
        int n = 0;
        int k = 0;
        n = sc.nextInt();
        k = sc.nextInt();
        for(int i = 0; i < n; i++){
            alunos.add(sc.next());
        }
        Collections.sort(alunos);
        System.out.println(alunos.get(k -1));
    }
    
}
