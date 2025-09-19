
package progheap2;

import java.util.PriorityQueue;
import java.util.Scanner;
public class Main {

    static Scanner sc = new Scanner(System.in);    
    public static void main(String[] args) {
       PriorityQueue<Processo> heap = new PriorityQueue(new heapMax());
       int op = 0;
       while(op != 4){
           op = menu();
           switch(op){
               case 1: 
                 heap.add(insert());
                 break;
               case 2:
                   System.out.println(heap);
                   break;
               case 3:
                   heap = execute(heap);
                   break;                                  
           }
       }
    }
    public static int menu(){
        int op;
        System.out.println("1 - Inserir processo");
        System.out.println("2 - Listar processos em fila de execução");
        System.out.println("3 - Executar processos");
        System.out.println("4 - Sair");        
        op = sc.nextInt();
        return op;
    }
    public static Processo insert(){
        Processo p = new Processo();
        System.out.println("Tamanho (Gb) : ");
        p.setTaman(sc.nextFloat());
        System.out.println("Nome : ");
        p.setNome(sc.next());
        System.out.println("Tipo (IO/CPU) : ");
        p.setTipo(sc.next().toUpperCase());
        System.out.println("Extensão : ");
        p.setExtensao(sc.next());
        return p;
    }
    public static PriorityQueue execute(PriorityQueue pQ){
        if(pQ.isEmpty()){
            System.out.println("Nenhum processo em fila de execução");
        }else{
            System.out.println("Processo em execução : " + pQ.poll());
        }         
         return pQ;
    }
}
