
package arvorebuscabinaria;
import java.util.Scanner;
import static arvorebuscabinaria.BST.*;
public class Main {
   static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
       ARVORE raiz = null;
       int op = 0;
       int val;
       while(op != 8){
           op = menu();
           switch(op){
               case 1:
                   System.out.println("Valor a ser inserido : ");
                   val = sc.nextInt();
                   raiz = inserir(raiz, val);
                   System.out.println("Inserido com sucesso !");
                   break;
               case 2:
                   if(raiz == null){
                       System.out.println("Árvore vazia.");
                   }else{
                       System.out.println("\tImprimindo em pré ordem");
                       imprPreOrd(raiz);
                   }
                    System.out.println("--------------------");
                   break;
               case 3:
                   if(raiz == null){
                       System.out.println("Árvore vazia.");
                   }else{
                       System.out.println("\tImprimindo em ordem");
                       imprEmOrd(raiz);
                   }
                    System.out.println("--------------------");
                   break;
               case 4:
                   if(raiz == null){
                       System.out.println("Árvore vazia.");
                   }else{
                       System.out.println("\tImprimindo em pós ordem");
                       imprPosOrd(raiz);
                   }
                    System.out.println("--------------------");
                   break;
               case 5:                   
                   if (raiz == null) {
                       System.out.println("Árvore vazia ! Insira elementos antes de pesquisar.");
                   }else{
                      System.out.println("Informe o valor que deseja encontrar : ");
                        int aux = sc.nextInt();
                        ARVORE aux2;                         
                        try{
                           aux2 = pesqVal(raiz,aux);
                           System.out.println("Valor " + aux2.val + " encontrado.");
                        }catch(NullPointerException e){
                            System.out.println("Valor não encontrado !");
                        }                        
                   }  
                   break;
               case 6:
                   if(raiz != null){
                    System.out.println("Informe o valor que deseja remover : ");
                    int x = sc.nextInt();
                    excluirVal(raiz, x);
                       System.out.println("Removido com sucesso !");
                   }else{
                       System.out.println("Árvore vazia !");
                   }                   
                   break;
               case 7:
                   raiz = null;
                   System.out.println("Árvore zerada com sucesso !");
           }
       }
    }
    static int menu(){
        int n;
        System.out.println("1 - Inserir elemento");
        System.out.println("2 - Imprimir pré-ordem");
        System.out.println("3 - Imprimir em-ordem");
        System.out.println("4 - Imprimir pós-ordem");
        System.out.println("5 - Pesquisar elemento");
        System.out.println("6 - Excluir elemento");
        System.out.println("7 - Limpar árvore");
        n = sc.nextInt();
        return n;
    }
}
