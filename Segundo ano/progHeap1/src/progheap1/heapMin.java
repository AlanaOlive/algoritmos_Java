
package progheap1;
import java.util.Comparator;

public class heapMin implements Comparator<Integer>{    
    @Override
    public int compare(Integer t, Integer t1) {
       int value = t.compareTo(t1);
       if (value < 0) {
            return -1;
        } else if (value > 0) {
            return 1;
        } else {
            return 0;
        }
    }   
}
    
    

