
package progheap2;
import java.util.Comparator;
public class heapMax implements Comparator<Processo>{
    @Override
    public int compare(Processo t, Processo t1) {
        Boolean value = t.equals(t1);
        if(value.equals("CPU")){
            return -1;
        }else if(value.equals("IO")){
            return 0;
        }else{
            return 0;
        }
    }
}
