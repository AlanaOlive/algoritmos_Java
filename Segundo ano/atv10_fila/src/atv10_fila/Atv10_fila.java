
package atv10_fila;
/*o tipo de processo refere-se à ser CPU bound ou IO bound, e o tamanho é em bytes*/

import java.util.Scanner;
import java.util.ArrayList;
import java.util.LinkedList;

public class Atv10_fila {

    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        int tipList = 0;
        tipList = menu(tipList);
        LinkedList<Processo> lD = new LinkedList();
        ArrayList<Processo> aL = new ArrayList();
        while(true){
            if(tipList == 1){                
                int op = 0;
                    op = subMenu();                
                switch(op){
                    case 1 : 
                        lD.addLast(scPr());
                        break;
                    case 2 :
                        lD.removeFirst();
                        break;
                    case 3 : 
                        listar(lD);
                        break;
                }
                
            }else{
               
                int op = subMenu();
                switch(op){
                    case 1 :
                        aL.add(scPr());
                        break;
                    case 2 : 
                        aL.remove(0);
                        break;
                    case 3 : 
                        listar(aL);
                        break;
                }                
            }
        }
    }
    static int menu(int op){
        System.out.println("Selecione o tipo de lista : ");
        System.out.println("1 - LinkedList");
        System.out.println("2 - ArrayList");
        op = sc.nextInt();
        return op;
    }
    static int subMenu(){
        int op = 0;
        System.out.println("\tSelecione a operação :");
        System.out.println("1 - Adicionar processo na fila de execução");
        System.out.println("2 - Remover processo da fila de execução");
        System.out.println("3 - Listar processos em fila");
        op = sc.nextInt();
        return op;
    }
    static Processo scPr(){
        Processo p = new Processo();
        System.out.println("\tPreenchendo dados...");
        System.out.println("Nome :");
        p.setNome(sc.next());
        System.out.println("Tipo : ");
        p.setTipo(sc.next());
        System.out.println("Tamanho : ");
        p.setTam(sc.nextFloat());
        System.out.println("Horário de acesso :");
        p.setHAcess(sc.next());
        return p;
    }
    static void listar(LinkedList<Processo>p){
        System.out.println("\tProcessos em fila de execução");
        for(int i = 0; i < p.size();i++){
            System.out.println(p.get(i));
        }        
    }
    static void listar(ArrayList<Processo>p){  
        System.out.println("\tProcessos em fila de execução");
        for(int i =0; i < p.size();i++){
            System.out.println(p.get(i));
        }        
    }
}
