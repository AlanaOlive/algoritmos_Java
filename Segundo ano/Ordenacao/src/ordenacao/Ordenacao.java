
package ordenacao;
import java.util.Scanner;
//merge sort não funfou :(
//quick sort não fiz porque não entendi ;-;
public class Ordenacao {

   static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        Ordenar ord = new Ordenar();
        ord.doVet();
        int op = 0;
        menu();
        op = sc.nextInt();
        switch (op) {
            case 1:
                System.out.println("\tVetor original :");
                impr(ord);
                ord.bubbleSort();
                System.out.println("\tVetor ordenado :");
                impr(ord);
                break;
            case 2:
                System.out.println("\tVetor original :");
                impr(ord);
                ord.insertionSort();
                System.out.println("\tVetor ordenado :");
                impr(ord);
                break;
            case 3:
                System.out.println("\tVetor original :");
                impr(ord);
                ord.selectionSort();
                System.out.println("\tVetor ordenado :");
                impr(ord);
                break;                
            case 4:
                System.out.println("\tVetor original : ");
                impr(ord);
                ord.mergeSort(0, ord.v.length);
                System.out.println("\tVetor ordenado :");
                impr(ord);
                break;
            case 5:
            default:
                break;
        }
        
    }
    private static void menu(){
        System.out.println("\tMétodo de ordenação :");
        System.out.println("1 - BubleSort");
        System.out.println("2 - InsertionSort");
        System.out.println("3 - SelectionSort");
        System.out.println("4 - MergeSort");
        System.out.println("5 - QuickSort");    
        System.out.println("6 - Sair");
    }
    static void impr(Ordenar o){        
        for(int i = 0; i < o.v.length;i++){
            System.out.print(o.v[i]+ " ");
        }
        System.out.println("");
    }
}
