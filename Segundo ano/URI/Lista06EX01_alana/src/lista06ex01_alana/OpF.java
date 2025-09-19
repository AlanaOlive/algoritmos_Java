
package lista06ex01_alana;
import java.util.Scanner;
import java.util.LinkedList;

public class OpF {    
    Scanner sc = new Scanner(System.in);
    float media = 0f;
    LinkedList<Integer> list = new LinkedList<Integer>();
    public void add(){
        list.add(sc.nextInt());
    }
    public void calc(){
        for(int i = 0; i < list.size();i++){
            media+= list.get(i);
        }
        media = media/list.size();
    }

    @Override
    public String toString() {
        return "OpF{" + "Media = " + media + '}';
    }
    
}
