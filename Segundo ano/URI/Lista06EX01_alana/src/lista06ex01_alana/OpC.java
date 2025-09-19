
package lista06ex01_alana;

import java.util.Scanner;
import java.util.ArrayList;

public class OpC {
    Scanner sc = new Scanner(System.in);
    public ArrayList<String> ci = new ArrayList<String>();
    public void scan(){
        ci.add(sc.next());
    }
    public void remove(){
        ci.remove(2);
    }

    @Override
    public String toString() {
        return "OpC{" + "cidades informadas = " + ci + '}';
    }

   
}
