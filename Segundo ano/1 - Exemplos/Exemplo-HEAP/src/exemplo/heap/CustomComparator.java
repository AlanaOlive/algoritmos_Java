package exemplo.heap;

import java.util.Comparator;

/*     
        Essa classe é utilizada para realizar a sobrescrita do método compare;
        Observamos que o comportamento sempre foi em realizar o heap-min, 
        essa método sobrescrito realiza a inversão da comparação.

        Para utilizá-lo basta passar como parâmetro o construtor do CustomComparator   

        PriorityQueue<Integer> numbers = new PriorityQueue<>(new CustomComparator());
 */

class CustomComparator implements Comparator<Integer> {

    @Override
    public int compare(Integer number1, Integer number2) {
        int value = number1.compareTo(number2);

// elements are sorted in reverse order
        if (value > 0) {
            return -1;
        } else if (value < 0) {
            return 1;
        } else {
            return 0;
        }
    }
}
