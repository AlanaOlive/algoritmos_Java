
package lista06ex01_alana;

import java.util.Scanner;
import java.util.ArrayList;
public class OpA {
    static Scanner sc = new Scanner(System.in);
    public ArrayList<String> cores =  new ArrayList<String>();
    
    public void  scCores(){
        cores.add(sc.next());
    }

    @Override
    public String toString() {
        return "Cores informadas :{"+ cores + '}';
    }
    
}
