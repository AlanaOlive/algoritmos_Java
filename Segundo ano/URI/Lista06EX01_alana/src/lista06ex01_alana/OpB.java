
package lista06ex01_alana;

import java.util.ArrayList;
import java.util.Scanner;
public class OpB {
    static Scanner sc = new Scanner(System.in);
    ArrayList<String> lmentos = new ArrayList<String>();
    public void scan(){
        lmentos.add(sc.next());
    }
    public void add(){
        lmentos.add(0,"lmento");
    }

    @Override
    public String toString() {
        return "OpB{" + "lmentos=" + lmentos + '}';
    }
    
}
