
package lista06ex01_alana;

import java.util.ArrayList;
import java.util.Collections;

public class OpD {
    public ArrayList<String> aL = new ArrayList<String>();
  public void adc(){
      aL.add("Algoritmos");
      aL.add("e");
      aL.add("Estruturas");
      aL.add("de");
      aL.add("Dedos");      
  }
    public void reverse(){
        Collections.reverse(aL);
    }

    @Override
    public String toString() {
        return "OpD{" + "DEA = " + aL + '}';
    }
    
}
