
package lista06ex01_alana;

import java.util.LinkedList;
import java.util.Scanner;
import java.util.Collections;
public class OpE {
    public int maior = 0;
    public int menor = 0;
    Scanner sc = new Scanner(System.in);
    LinkedList<Integer> list = new LinkedList<Integer>();
    public void add(){
        list.add(sc.nextInt());
    }
    public void encM(){
        Collections.sort(list);
        menor = list.getFirst();
        maior = list.getLast();
    }

    @Override
    public String toString() {
        return "OpE{" + " Maior valor = " + maior 
                + " Menor valor = " + menor 
                + " Lista ordenada = " + list + '}';
    }
    
    
}
