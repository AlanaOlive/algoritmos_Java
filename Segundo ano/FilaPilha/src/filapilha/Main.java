
package filapilha;

/**
 *
 * @author ALANA
 */
import java.util.Scanner;
public class Main {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int op1 = 0; 
        Fila f = new Fila();  
        Pilha p = new Pilha();
        op1 = menu(op1);
            while (true) {            
            if(op1 == 1) {                
                    int op2 = 0;                    
                    op2 = subMenu();
                    switch(op2){
                        case 1 :
                           f.enfileirar(scLi());
                           break;
                        case 2 : 
                            f.isEmpty();
                            impr(f);
                            break;
                        case 3 :
                            impr(f);
                            break;
                    }
                    
            }else{
                int op2 = submenu();
                switch(op2){
                    case 1 :
                        p.empilhar(scLi());
                        break;
                    case 2 : 
                        p.isEmpty();
                        break;
                    case 3 :
                        impr(p);
                        break;
                }
            }
        }   
       
    }
    static int menu(int op){
        System.out.println("\tDeseja usar fila ou pilha : ");
        System.out.println("1 - fila");
        System.out.println("2 - pilha");
        op = sc.nextInt();
        return op;
    }
    static int subMenu(){
        int op = 0;
        System.out.println("\tOperações :");
        System.out.println("1 - enfileirar livro");
        System.out.println("2 - desenfileirar livro");
        System.out.println("3 - Mostrar fila");
        op = sc.nextInt();
        return op;
    }
    static int submenu(){
        int op = 0;
        System.out.println("\tOperações :");
        System.out.println("1 - empilhar livro");
        System.out.println("2 - desempilhar livro");
        System.out.println("3 - Mostrar fila");
        op = sc.nextInt();
        return op;
    }
    static Livro scLi(){
        Livro l = new Livro();
        System.out.print("ID do livro : ");
        l.setId(sc.nextInt());
        sc.nextLine();
        System.out.print("Título do livro : ");
        l.setTitulo(sc.nextLine());
        System.out.print("Autor do livro : ");
        l.setAutor(sc.nextLine());        
        System.out.print("Valor do livro (R$): ");
        l.setValor(sc.nextFloat());
        sc.nextLine();
        return l;
    }
    static void impr(Fila f){        
        System.out.println("\tLivros em fila : ");
        f.mostrar();
    }
    static void impr(Pilha p){
        System.out.println("\tLivros em fila : ");
        p.mostrar();
    }
}
