
package progheap1;

import java.util.Random;
import java.util.PriorityQueue;

public class Main {

    static Random rand = new Random();
    public static void main(String[] args) {
        int [] vet = new int[10];        
        PriorityQueue<Integer> pQ1 = new PriorityQueue(new heapMin());
        PriorityQueue<Integer> pQ2 = new PriorityQueue(new heapMax());
        for(int i = 0; i < vet.length; i++){
            vet[i] = rand.nextInt(99);
            pQ1.add(vet[i]);
            pQ2.add(vet[i]);
        }
        System.out.println("---\tHeapMin\t---");        
        impr(pQ1);
        System.out.println("------\tRemovendo 4 elementos\t-------");        
        for(int i = 0; i < 4;i++){
            System.out.println("Elemento removido : " + pQ1.remove());
            impr(pQ1);
        }
        System.out.println("*************************************");
        System.out.println("---\tHeapMax\t---");
        impr(pQ2);
        
    }
    public static void impr(PriorityQueue p){        
            System.out.println(p);
        
    }
}
