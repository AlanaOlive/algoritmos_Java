
package filapilha;
import java.util.LinkedList;
public class Pilha {
    LinkedList<Livro> pilha = new LinkedList();
    public LinkedList isEmpty(){
        boolean boo;
        if(pilha.isEmpty()){
            boo = true;
            System.out.println("Não há objetos a serem removidos da pilha");
        }else{           
        pilha.removeFirst();            
        }
        return pilha;
    }
    public LinkedList<Livro> empilhar(Livro l){
        pilha.addFirst(l);
        return pilha;
    }  
    public void mostrar(){
        for(int i = 0; i < pilha.size();i++){            
            System.out.println("ID......: " + pilha.get(i).getId());
            System.out.println("Titulo..: "+ pilha.get(i).getTitulo());
            System.out.println("Autor...: " + pilha.get(i).getAutor());
            System.out.format("Valor(R$): %.2f" , pilha.get(i).getValor() );
            System.out.println(" ");
            System.out.println("\t-------------");
        }
    }
}
