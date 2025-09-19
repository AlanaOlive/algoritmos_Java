
package progheap1;
import java.util.Comparator;
public class heapMax implements Comparator<Integer>{

    @Override
    public int compare(Integer t, Integer t1) {
        Integer value = t.compareTo(t1);
        if(value > 0){
            return -1;
        }else if(value < 0){
            return 0;
        }else{
            return 0;
        }
    }
    
}
